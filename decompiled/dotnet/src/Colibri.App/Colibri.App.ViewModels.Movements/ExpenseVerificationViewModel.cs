using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Text.RegularExpressions;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Movements;

public class ExpenseVerificationViewModel : BaseViewModel, IQueryAttributable
{
	private const string TakePhoto = "TakePhoto";

	private const string UploadFile = "UploadFile";

	private readonly ICameraService _cameraService;

	private readonly IFilePickerService _filePickerService;

	private readonly IExpenseVerificationService _expenseVerificationService;

	[ObservableProperty]
	private Movement selectedMovement;

	private ExpenseVerificationRequest _request;

	[ObservableProperty]
	private string attachmentFileName;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? takePhotoCommand;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? filePickerCommand;

	public IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		_ = 1;
		try
		{
			ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
			_loadingService.ShowLoading();
			if (_request != null)
			{
				await SendExpenseForVerificationAsync(_request);
			}
			else
			{
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTE"), TextResourceProvider.GetCopy("LBL_ALRT_EV_NOK"), TextResourceProvider.GetCopy("BTN_OK"));
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueCommand", exception);
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
		}
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand CancelCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, CancelCommand);
		await BaseViewModel.OnBackPagePressedCommandAsync();
		ChangeCanExecuteCommand(canExecute: true, CancelCommand);
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public Movement SelectedMovement
	{
		get
		{
			return selectedMovement;
		}
		[MemberNotNull("selectedMovement")]
		set
		{
			if (!EqualityComparer<Movement>.Default.Equals(selectedMovement, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.SelectedMovement);
				selectedMovement = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.SelectedMovement);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string AttachmentFileName
	{
		get
		{
			return attachmentFileName;
		}
		[MemberNotNull("attachmentFileName")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(attachmentFileName, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.AttachmentFileName);
				attachmentFileName = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.AttachmentFileName);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand TakePhotoCommand => takePhotoCommand ?? (takePhotoCommand = new AsyncRelayCommand(TakePhotoAsync));

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand FilePickerCommand => filePickerCommand ?? (filePickerCommand = new AsyncRelayCommand(FilePickerAsync));

	public ExpenseVerificationViewModel(ICameraService cameraService, IFilePickerService filePickerService, IExpenseVerificationService expenseVerificationService)
	{
		_cameraService = cameraService;
		_filePickerService = filePickerService;
		_expenseVerificationService = expenseVerificationService;
		Navigation = NavigationProvider.GetNavigation();
	}

	public void ApplyQueryAttributes(IDictionary<string, object> query)
	{
		if (query.TryGetValue("Account", out var obj) && obj != null && query.TryGetValue("Movement", out var obj2) && obj2 != null)
		{
			CurrentAccount = obj as Account;
			SelectedMovement = obj2 as Movement;
			OnPropertyChanged("SelectedMovement");
		}
	}

	[RelayCommand]
	private async Task TakePhotoAsync()
	{
		FileResult fileResult = await _cameraService.TakePhotoAsync();
		if (fileResult != null)
		{
			_request = new ExpenseVerificationRequest
			{
				FileName = fileResult.FileName,
				ContentType = fileResult.ContentType,
				FileData = await DataConverter.FileResultToBytesAsync(fileResult),
				AccountNumber = CurrentAccount.AccountNumber,
				ProcessorTransactionId = SelectedMovement.ProcessorTransaccionID,
				Date = SelectedMovement.DateTime,
				Amount = SelectedMovement.Balance
			};
			AttachmentFileName = _request.FileName;
			OnPropertyChanged("AttachmentFileName");
		}
	}

	[RelayCommand]
	private async Task FilePickerAsync()
	{
		FileResult fileResult = await _filePickerService.PickFileAsync();
		if (fileResult != null)
		{
			_request = new ExpenseVerificationRequest
			{
				FileName = fileResult.FileName,
				ContentType = fileResult.ContentType,
				FileData = await DataConverter.FileResultToBytesAsync(fileResult),
				AccountNumber = CurrentAccount.AccountNumber,
				ProcessorTransactionId = SelectedMovement.ProcessorTransaccionID,
				Date = SelectedMovement.DateTime,
				Amount = SelectedMovement.Balance
			};
			AttachmentFileName = _request.FileName;
			OnPropertyChanged("AttachmentFileName");
		}
	}

	private async Task SendExpenseForVerificationAsync(ExpenseVerificationRequest request)
	{
		DataColibri<ExpenseVerificationResponse> dataColibri = await _expenseVerificationService.SaveExpenseForVerificationAsync(request);
		if (dataColibri == null)
		{
			return;
		}
		Clarification clarification = new Clarification
		{
			ClarificationType = TypeOfClarification.ExpenseVerification,
			Movement = SelectedMovement,
			Account = CurrentAccount
		};
		if (dataColibri.Success)
		{
			Match match = Regex.Match(dataColibri.Data.Message, "folio:\\s*([^\\.\\s]+)");
			if (match.Success)
			{
				clarification.Folio = match.Groups[1].Value;
			}
		}
		ClarificationResult page = ServiceLocator.GetService<ClarificationResult>();
		await page.LoadInitialDataAsync(clarification, dataColibri.Success);
		await Navigation.PushAsync(page);
	}
}
