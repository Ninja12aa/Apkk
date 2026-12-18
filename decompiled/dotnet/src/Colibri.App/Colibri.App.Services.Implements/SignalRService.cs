using System;
using System.Net;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.AspNetCore.Http.Connections;
using Microsoft.AspNetCore.Http.Connections.Client;
using Microsoft.AspNetCore.SignalR.Client;
using Microsoft.Maui.Storage;

namespace Colibri.App.Services.Implements;

public class SignalRService(LocalDbService localDB, IColibriNotificationService notificationService) : ISignalRService
{
	private HubConnection _hubConnection;

	private readonly IColibriNotificationService _colibriNotificationService = notificationService;

	private readonly LocalDbService _localDB = localDB;

	private readonly ILogService _logService = ServiceLocator.GetService<ILogService>();

	public bool IsOnline { get; private set; }

	public async Task InitConnectionAsync()
	{
		string baseUrlSignalR = _localDB.GetSettingApp(GetAppSettings.SignalR.ToString());
		string text = baseUrlSignalR + await SecureStorage.Default.GetAsync("SignalRToken");
		_hubConnection = new HubConnectionBuilder().WithUrl(text, (HttpConnectionOptions opt) =>
		{
			opt.SkipNegotiation = true;
			opt.Transports = HttpTransportType.WebSockets;
		}).WithAutomaticReconnect(new TimeSpan[5]
		{
			TimeSpan.Zero,
			TimeSpan.FromSeconds(2L),
			TimeSpan.FromSeconds(10L),
			TimeSpan.FromSeconds(20L),
			TimeSpan.FromSeconds(30L)
		}).Build();
		_hubConnection.On("ReceiveMessage", (string message) =>
		{
			OnMessageReceived(message);
		});
		_hubConnection.Reconnecting += HubConnection_Reconnecting;
		_hubConnection.Reconnected += HubConnection_Reconnected;
		_hubConnection.Closed += HubConnection_ClosedAsync;
		_logService.LogInformation("InitConnectionAsync", "Configuración del hub finalizada. Configuración para iniciar la conexión URL HUB CONNECTION: " + text);
		await StartConnectionAsync();
	}

	public async Task StartConnectionAsync()
	{
		try
		{
			if (_hubConnection.State != HubConnectionState.Disconnected)
			{
				return;
			}
			await _hubConnection.StartAsync();
			if (_hubConnection.State == HubConnectionState.Connected)
			{
				IsOnline = true;
				_logService.LogInformation("StartConnectionAsync", "Conexión con el hub exitosamente.");
			}
		}
		catch (OperationCanceledException exception)
		{
			IsOnline = false;
			_logService.LogError("StartConnectionAsync", exception);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.SignalRError);
		}
		catch (WebException exception2)
		{
			IsOnline = false;
			_logService.LogError("StartConnectionAsync", exception2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.Offline);
		}
		catch (ObjectDisposedException exception3)
		{
			IsOnline = false;
			_logService.LogError("StartConnectionAsync", exception3);
		}
		catch (Exception exception4)
		{
			IsOnline = false;
			_logService.LogError("StartConnectionAsync", exception4);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.SignalRError);
		}
	}

	public async Task SendMessageAsync(string message)
	{
		await _hubConnection.SendAsync("SendMessage", message);
	}

	public void OnMessageReceived(string messag)
	{
		_colibriNotificationService.OnSignalRMessageReceived(new object(), messag);
	}

	public async Task StopConnectionAsync()
	{
		_ = 1;
		try
		{
			await _hubConnection.StopAsync();
			await _hubConnection.DisposeAsync();
			IsOnline = false;
			_logService.LogInformation("StopConnectionAsync", "Conexión con el hub finalizada");
		}
		catch (Exception exception)
		{
			IsOnline = false;
			_logService.LogError("StopConnectionAsync", exception);
		}
	}

	private Task HubConnection_Reconnecting(Exception ex)
	{
		IsOnline = false;
		_logService.LogInformation("Reconnecting", $"Status del hub: RECONECTANDO... \n Error: {ex}");
		WeakReferenceMessenger.Default.Send(this);
		return Task.CompletedTask;
	}

	private Task HubConnection_Reconnected(string arg)
	{
		IsOnline = true;
		_logService.LogInformation("Reconnected", "Status del hub: RECONECTADO. \n Info: " + arg);
		return Task.CompletedTask;
	}

	private async Task HubConnection_ClosedAsync(Exception ex)
	{
		IsOnline = false;
		_logService.LogInformation("Closed", $"Status del hub: DESCONECTADO. \n Error: {ex}");
		if (SessionManager.Instance.IsActiveUserSession)
		{
			await StartConnectionAsync();
		}
	}
}
