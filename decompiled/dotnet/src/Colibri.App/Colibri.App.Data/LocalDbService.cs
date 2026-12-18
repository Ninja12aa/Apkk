using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Models.DataBase;
using Colibri.Models.Enums;
using Microsoft.Maui.ApplicationModel;
using SQLite;

namespace Colibri.App.Data;

public class LocalDbService
{
	private readonly ILogService _logService = ServiceLocator.GetService<ILogService>();

	private SQLiteAsyncConnection _connection;

	private string DbKey { get; set; }

	public LocalDbService()
	{
		Task.Run(async () =>
		{
			await InitAsync();
		});
	}

	public async Task InsertItemAsync(object o)
	{
		try
		{
			await _connection.InsertAsync(o);
		}
		catch (SQLiteException exception)
		{
			_logService.LogError("InsertItemAsync", exception);
		}
	}

	public async Task UpdateItemAsync(object o)
	{
		try
		{
			await _connection.UpdateAsync(o);
		}
		catch (SQLiteException exception)
		{
			_logService.LogError("UpdateItemAsync", exception);
		}
	}

	public async Task<int> DeleteAllItemsAsync<T>()
	{
		int result = -1;
		try
		{
			result = await _connection.DeleteAllAsync<T>();
		}
		catch (Exception exception)
		{
			_logService.LogError("DeleteAllItemsAsync", exception);
		}
		return result;
	}

	public IEnumerable<T> GetTable<T>(Func<T, bool> whereFilter = null) where T : new()
	{
		try
		{
			if (whereFilter == null)
			{
				whereFilter = (T TModel) => true;
			}
			return _connection.Table<T>().ToListAsync().Result.Where((T x) => whereFilter(x)).ToList();
		}
		catch (Exception exception)
		{
			_logService.LogError("GetTable", exception);
			return new List<T>();
		}
	}

	public string GetSettingApp(string setting)
	{
		string empty = string.Empty;
		try
		{
			if (!Enum.IsDefined(typeof(GetAppSettings), setting))
			{
				_logService.LogInformation("GetSettingApp", "Setting no encontrado: " + setting);
				return string.Empty;
			}
			TAppUrlSettings tAppUrlSettings = GetTable<TAppUrlSettings>().ToList().Find((TAppUrlSettings o) => o.Key == setting.ToString());
			empty = tAppUrlSettings.Value;
			_logService.LogInformation("GetSettingApp", "Se obtuvo " + setting + " con el valor " + empty);
			return empty;
		}
		catch (Exception exception)
		{
			_logService.LogError("GetSettingApp", exception);
			return string.Empty;
		}
	}

	public async Task CleanUserSessionDataAsync()
	{
		_ = 1;
		try
		{
			await DeleteAllItemsAsync<TAccount>();
			await DeleteAllItemsAsync<TPocket>();
			_logService.LogInformation("CleanUserSessionDataAsync", "Se eliminaron los datos de usuario.");
		}
		catch (Exception exception)
		{
			_logService.LogError("CleanUserSessionDataAsync", exception);
		}
	}

	private async Task InitAsync()
	{
		_logService.LogInformation("InitAsync", "Inicializando base de datos local...");
		if (_connection != null)
		{
			return;
		}
		try
		{
			DbKey = "KeyDBTengo";
			_connection = await GetConnectionAsync(DbKey);
			await CreateTablesAppAsync();
			if (ValidateAppUpdate())
			{
				await DeleteDefaultDataAsync();
				await InsertDefaultDataAsync();
			}
			_logService.LogInformation("LocalDbService", "Los objetos de la base de datos han sido creados.");
		}
		catch (Exception exception)
		{
			_logService.LogError("InitAsync", exception);
		}
	}

	private async Task CreateTablesAppAsync()
	{
		await CreateTableAsync<TSettings>();
		await CreateTableAsync<TAppUrlSettings>();
		await CreateTableAsync<TAccount>();
		await CreateTableAsync<TClarificationType>();
		await CreateTableAsync<TPocket>();
	}

	private async Task CreateTableAsync<T>()
	{
		try
		{
			await _connection.CreateTableAsync(typeof(T));
			_logService.LogInformation("CreateTableAsync", typeof(T).FullName + " ha sido creado.");
		}
		catch (SQLiteException exception)
		{
			_logService.LogError("CreateTableAsync", exception);
		}
	}

	private async Task InsertDefaultDataAsync()
	{
		_logService.LogInformation("InsertDefaultDataAsync", "Insertando datos default...");
		await _connection.InsertAllAsync(TSettings.ConvertToTableDB());
		await _connection.InsertAllAsync(new AppUrlSettingsDefault().ConvertToTableDB());
	}

	private async Task DeleteDefaultDataAsync()
	{
		_logService.LogInformation("DeleteDefaultDataAsync", "Eliminando datos default...");
		await DeleteAllItemsAsync<TSettings>();
		await DeleteAllItemsAsync<TAppUrlSettings>();
	}

	private bool ValidateAppUpdate()
	{
		string text = GetTable<TSettings>().ToList().Find((TSettings o) => o.Key == "CurrentAppVersionKey")?.Value;
		if (string.IsNullOrEmpty(text))
		{
			_logService.LogInformation("ValidateAppUpdate", "Insertando datos por primera vez ya que no se encontro key para Current Version");
			return true;
		}
		Version.TryParse(text, out Version version);
		Version.TryParse(AppInfo.Current.VersionString, out Version version2);
		_logService.LogInformation("ValidateAppUpdate", "Validando versionado de app. Cuerrent Version: " + text + " - New Versión: " + AppInfo.Current.VersionString);
		if (version2 != version)
		{
			return true;
		}
		return false;
	}

	private static async Task<SQLiteAsyncConnection> GetConnectionAsync(string dbKey)
	{
		_ = string.Empty;
		_ = string.Empty;
		string folderPath = Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData);
		string path = Path.Combine(folderPath, "RandomDBTengo.db3");
		string pathCy = Path.Combine(folderPath, "RandomDBCyTengo.db3");
		if (File.Exists(path))
		{
			SQLiteAsyncConnection connectionPlainDb = new SQLiteAsyncConnection(path, SQLiteOpenFlags.ReadWrite | SQLiteOpenFlags.Create | SQLiteOpenFlags.FullMutex);
			await connectionPlainDb.ExecuteAsync($"ATTACH DATABASE '{pathCy}' AS encrypted KEY '{dbKey}';");
			await connectionPlainDb.ExecuteScalarAsync<string>("SELECT sqlcipher_export('encrypted');", Array.Empty<object>());
			await connectionPlainDb.ExecuteAsync("DETACH DATABASE encrypted;");
			await connectionPlainDb.CloseAsync();
			File.Delete(path);
		}
		SQLiteConnectionString sQLiteConnectionString = new SQLiteConnectionString(pathCy, SQLiteOpenFlags.ReadWrite | SQLiteOpenFlags.Create | SQLiteOpenFlags.FullMutex, true, dbKey);
		return new SQLiteAsyncConnection(sQLiteConnectionString);
	}
}
