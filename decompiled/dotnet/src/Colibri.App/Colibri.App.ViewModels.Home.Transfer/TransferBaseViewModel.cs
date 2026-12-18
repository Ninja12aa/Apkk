using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.AppServices.Managers;
using Colibri.App.Features.Home.Transfer;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Enums.Otp;
using Colibri.App.Models.Otp;
using Colibri.App.Models.Transfer;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Home.Transfer;

public class TransferBaseViewModel : BaseViewModel
{
	protected IOtpLogicService _otpLogicService;

	protected ITransferC2CLogicService _transferC2cLogicService;

	[ObservableProperty]
	private TransferItem origin;

	[ObservableProperty]
	private TransferItem destination;

	protected readonly VerificationType VerificationType;

	[ObservableProperty]
	private decimal amount;

	[ObservableProperty]
	private string concept;

	[ObservableProperty]
	private string currencyCode;

	[ObservableProperty]
	private Transaction transferData;

	public IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
		await ContinueAsync();
		ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand CancelCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, CancelCommand);
		await Navigation.PopToRootAsync();
		ChangeCanExecuteCommand(canExecute: true, CancelCommand);
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public TransferItem Origin
	{
		get
		{
			return origin;
		}
		[MemberNotNull("origin")]
		set
		{
			if (!EqualityComparer<TransferItem>.Default.Equals(origin, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Origin);
				origin = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Origin);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public TransferItem Destination
	{
		get
		{
			return destination;
		}
		[MemberNotNull("destination")]
		set
		{
			if (!EqualityComparer<TransferItem>.Default.Equals(destination, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Destination);
				destination = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Destination);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public decimal Amount
	{
		get
		{
			return amount;
		}
		set
		{
			if (!EqualityComparer<decimal>.Default.Equals(amount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Amount);
				amount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Amount);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Concept
	{
		get
		{
			return concept;
		}
		[MemberNotNull("concept")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(concept, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Concept);
				concept = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Concept);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CurrencyCode
	{
		get
		{
			return currencyCode;
		}
		[MemberNotNull("currencyCode")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(currencyCode, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CurrencyCode);
				currencyCode = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CurrencyCode);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public Transaction TransferData
	{
		get
		{
			return transferData;
		}
		[MemberNotNull("transferData")]
		set
		{
			if (!EqualityComparer<Transaction>.Default.Equals(transferData, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.TransferData);
				transferData = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.TransferData);
			}
		}
	}

	protected virtual async Task<bool> SendOtpAsync(VerificationType type)
	{
		bool result = false;
		string addressee = await SessionManager.Instance.GetUserContactDetailsAsync(type);
		if (string.IsNullOrEmpty(addressee))
		{
			_loadingService.HideLoading();
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTE"), TextResourceProvider.GetCopy("MGTERDC"), TextResourceProvider.GetCopy("BNTA"), null);
			return result;
		}
		string lada = await SecureStorage.Default.GetAsync("LadaKey");
		OtpResponse otpResponse = await _otpLogicService.SendOtpAsync(new OptRequest
		{
			Tipo = ((type != VerificationType.SMS) ? TipoOtp.Correo : TipoOtp.Celular),
			Multilenguage = Multilenguage.Es,
			Destinatario = addressee,
			GenerarPara = ((type == VerificationType.SMS) ? GenerarPara.Celular : GenerarPara.Email),
			Titulo = TextResourceProvider.GetCopy("MGTBB"),
			Cuerpo = TextResourceProvider.GetCopy("MGTCV"),
			Lada = lada
		});
		if (otpResponse != null && otpResponse.Status == 1)
		{
			result = true;
		}
		else
		{
			_loadingService.HideLoading();
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTE"), TextResourceProvider.GetCopy("MGTESCV"), TextResourceProvider.GetCopy("BNTA"), null);
		}
		return result;
	}

	protected virtual async Task<bool> ValidateOtpAsync(VerificationType type, string code)
	{
		string addressee = await SessionManager.Instance.GetUserContactDetailsAsync(type);
		if (string.IsNullOrEmpty(addressee))
		{
			_loadingService.HideLoading();
			await _alertService.ShowAlertAsync("Error", TextResourceProvider.GetCopy("MGTERDC"), "Aceptar", null);
			return false;
		}
		string lada = await SecureStorage.Default.GetAsync("LadaKey");
		OtpResponse otpResponse = await _otpLogicService.ValidateOtpAsync(new OptRequest
		{
			Tipo = ((type != VerificationType.SMS) ? TipoOtp.Correo : TipoOtp.Celular),
			Multilenguage = Multilenguage.Es,
			Destinatario = addressee,
			GenerarPara = ((type == VerificationType.SMS) ? GenerarPara.Celular : GenerarPara.Email),
			Titulo = TextResourceProvider.GetCopy("MGTBB"),
			Cuerpo = TextResourceProvider.GetCopy("MGTCV"),
			Lada = lada,
			Codigo = code
		});
		if (!otpResponse.Error)
		{
			_loadingService.HideLoading();
			string message;
			if (otpResponse.CodeError == OtpCodeIndicator.Invalid.GetEnumDescription())
			{
				message = TextResourceProvider.GetCopy("MGTGIC");
			}
			else
			{
				message = ((!(otpResponse.CodeError == OtpCodeIndicator.Expired.GetEnumDescription())) ? TextResourceProvider.GetCopy("MGTETA") : TextResourceProvider.GetCopy("MGTRNC"));
			}
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTE"), message, TextResourceProvider.GetCopy("BNTA"), null);
			return false;
		}
		return true;
	}

	protected virtual async Task TransferCardToCardProcessAsync()
	{
		TransferResponseColibriResponse transferResponseColibriResponse = await _transferC2cLogicService.TransferC2CAsync(TransferData.Origin.Identifier, TransferData.Destination.Identifier, TransferData.Amount, TransferData.Concept);
		bool success = transferResponseColibriResponse?.Success ?? false;
		string message = ((!success) ? GetErrorMessage(transferResponseColibriResponse) : string.Empty);
		if (transferResponseColibriResponse != null && transferResponseColibriResponse.Success)
		{
			TransferData.DateFmt = DateTime.Now.ToString("dd/MM/yyyy hh:mm tt");
			TransferData.TransactionStatus = ProcessStatus.Success;
			if (TransferData.DestinationAccountData != null && TransferData.DestinationAccountData.SaveAccount)
			{
				await _transferC2cLogicService.SaveDestinationAccountAsync(TransferData.DestinationAccountData.Account, TransferData.DestinationAccountData.NickName);
			}
		}
		else
		{
			TransferData.TransactionStatus = ProcessStatus.Error;
			if (transferResponseColibriResponse != null && transferResponseColibriResponse.Errors != null && transferResponseColibriResponse.Errors.Any((ColibriError e) => e.Code == "Timeout"))
			{
				message = TextResourceProvider.GetCopy("LBL_MA_TIMEOUT");
				TransferData.TransactionStatus = ProcessStatus.Warning;
			}
		}
		Voucher service = ServiceLocator.GetService<Voucher>();
		service.LoadInitialData(TransferData, success, message);
		await Navigation.PushAsync(service);
	}

	protected virtual string GetErrorMessage(TransferResponseColibriResponse response)
	{
		string text = response?.Errors?.FirstOrDefault()?.Code;
		string copy = TextResourceProvider.GetCopy("MGTETA");
		if (text != null)
		{
			int length = text.Length;
			if (length != 4)
			{
				if (length == 6)
				{
					switch (text[5])
					{
					case '9':
						break;
					case '7':
						goto IL_0103;
					case '4':
						goto IL_0128;
					case '5':
						switch (text)
						{
						case "BXL805":
						case "BXL825":
							break;
						case "BXL815":
							goto IL_02a9;
						default:
							goto IL_02c3;
						}
						goto IL_024e;
					case '6':
						if (text == "BXL806" || text == "BXL826")
						{
							goto IL_024e;
						}
						goto IL_02c3;
					case '2':
						goto IL_01b7;
					case '3':
						if (text == "BXL823")
						{
							goto IL_024e;
						}
						if (text == "BXL813")
						{
							goto IL_02a9;
						}
						goto IL_02c3;
					case '1':
						goto IL_01fe;
					case '0':
						if (!(text == "BXL810"))
						{
							goto IL_02c3;
						}
						return TextResourceProvider.GetCopy("MGTETEW");
					case '8':
						goto IL_022f;
					default:
						goto IL_02c3;
						IL_02a9:
						return TextResourceProvider.GetCopy("MGTADNE");
					}
					switch (text)
					{
					case "BXL899":
						break;
					case "BXL809":
						return TextResourceProvider.GetCopy("MGTESRT");
					case "BXL829":
						goto IL_02b6;
					default:
						goto IL_02c3;
					}
					goto IL_0241;
				}
			}
			else
			{
				char c = text[3];
				if (c != '1')
				{
					if (c == '2' && text == "9002")
					{
						goto IL_0241;
					}
				}
				else if (text == "9001")
				{
					goto IL_0241;
				}
			}
		}
		goto IL_02c3;
		IL_022f:
		if (text == "BXL858")
		{
			goto IL_02b6;
		}
		goto IL_02c3;
		IL_01b7:
		if (text == "BXL822")
		{
			goto IL_024e;
		}
		if (text == "BXL812")
		{
			goto IL_029c;
		}
		goto IL_02c3;
		IL_0103:
		if (text == "BXL897")
		{
			goto IL_0241;
		}
		if (!(text == "BXL807"))
		{
			goto IL_02c3;
		}
		return TextResourceProvider.GetCopy("MGTEIA");
		IL_02c3:
		return copy;
		IL_0241:
		return TextResourceProvider.GetCopy("MGTETA");
		IL_01fe:
		if (!(text == "BXL821"))
		{
			if (!(text == "BXL811"))
			{
				goto IL_02c3;
			}
			return TextResourceProvider.GetCopy("MGTETFP");
		}
		return TextResourceProvider.GetCopy("MGTEDA");
		IL_024e:
		return TextResourceProvider.GetCopy("MGTETNAP");
		IL_029c:
		return TextResourceProvider.GetCopy("MGTAONE");
		IL_0128:
		switch (text)
		{
		case "BXL824":
			break;
		case "BXL804":
			goto IL_024e;
		case "BXL814":
			goto IL_029c;
		default:
			goto IL_02c3;
		}
		goto IL_0241;
		IL_02b6:
		return TextResourceProvider.GetCopy("MGTETL");
	}

	protected virtual async Task ContinueAsync()
	{
		await Task.CompletedTask;
	}

	protected virtual async Task TransferCardToCardAndPocketProcessAsync()
	{
		bool success = (await _transferC2cLogicService.TransferPocketAsync(CurrentAccount.AccountNumber, TransferData.Origin.Identifier, TransferData.Destination.Identifier, TransferData.Amount, TransferData.Concept))?.Success ?? false;
		string message = ((!success) ? TextResourceProvider.GetCopy("MGTETA") : string.Empty);
		if (success)
		{
			TransferData.DateFmt = DateTime.Now.ToString("dd/MM/yyyy hh:mm tt");
			TransferData.TransactionStatus = ProcessStatus.Success;
			if (TransferData.DestinationAccountData != null && TransferData.DestinationAccountData.SaveAccount)
			{
				await _transferC2cLogicService.SaveDestinationAccountAsync(TransferData.DestinationAccountData.Account, TransferData.DestinationAccountData.NickName);
			}
		}
		else
		{
			TransferData.TransactionStatus = ProcessStatus.Error;
		}
		Voucher service = ServiceLocator.GetService<Voucher>();
		service.LoadInitialData(TransferData, success, message);
		await Navigation.PushAsync(service);
	}

	protected async Task TransferProcessAsync()
	{
		if (TransferData.Origin.ItemType == TransferItemType.Pocket || TransferData.Destination.ItemType == TransferItemType.Pocket)
		{
			await TransferCardToCardAndPocketProcessAsync();
		}
		else
		{
			await TransferCardToCardProcessAsync();
		}
	}
}
