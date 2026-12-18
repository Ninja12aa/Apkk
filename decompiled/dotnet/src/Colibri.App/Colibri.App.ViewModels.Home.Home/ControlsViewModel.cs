using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Models.Controls;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Home.Home;

public class ControlsViewModel : BaseViewModel
{
	private readonly IControlsService _controlsService;

	private List<ControlResponse> _userControls;

	[ObservableProperty]
	private PickerItem useItInSelectedOption;

	[ObservableProperty]
	private PickerItem scheduleSelectedOption;

	[ObservableProperty]
	private PickerItem amountSelectedOption;

	[ObservableProperty]
	private List<PickerItem> useItInOptions = new List<PickerItem>();

	[ObservableProperty]
	private List<PickerItem> schedulesOptions = new List<PickerItem>();

	[ObservableProperty]
	private List<PickerItem> amountsOptions = new List<PickerItem>();

	[ObservableProperty]
	private ObservableCollection<ActionItem> shopsOptions;

	public IAsyncRelayCommand SaveCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, SaveCommand);
			_loadingService.ShowLoading();
			await SaveUserControlsAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("SaveCommand", exception);
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, SaveCommand);
		}
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public PickerItem UseItInSelectedOption
	{
		get
		{
			return useItInSelectedOption;
		}
		[MemberNotNull("useItInSelectedOption")]
		set
		{
			if (!EqualityComparer<PickerItem>.Default.Equals(useItInSelectedOption, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.UseItInSelectedOption);
				useItInSelectedOption = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.UseItInSelectedOption);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public PickerItem ScheduleSelectedOption
	{
		get
		{
			return scheduleSelectedOption;
		}
		[MemberNotNull("scheduleSelectedOption")]
		set
		{
			if (!EqualityComparer<PickerItem>.Default.Equals(scheduleSelectedOption, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ScheduleSelectedOption);
				scheduleSelectedOption = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ScheduleSelectedOption);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public PickerItem AmountSelectedOption
	{
		get
		{
			return amountSelectedOption;
		}
		[MemberNotNull("amountSelectedOption")]
		set
		{
			if (!EqualityComparer<PickerItem>.Default.Equals(amountSelectedOption, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.AmountSelectedOption);
				amountSelectedOption = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.AmountSelectedOption);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public List<PickerItem> UseItInOptions
	{
		get
		{
			return useItInOptions;
		}
		[MemberNotNull("useItInOptions")]
		set
		{
			if (!EqualityComparer<List<PickerItem>>.Default.Equals(useItInOptions, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.UseItInOptions);
				useItInOptions = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.UseItInOptions);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public List<PickerItem> SchedulesOptions
	{
		get
		{
			return schedulesOptions;
		}
		[MemberNotNull("schedulesOptions")]
		set
		{
			if (!EqualityComparer<List<PickerItem>>.Default.Equals(schedulesOptions, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.SchedulesOptions);
				schedulesOptions = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.SchedulesOptions);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public List<PickerItem> AmountsOptions
	{
		get
		{
			return amountsOptions;
		}
		[MemberNotNull("amountsOptions")]
		set
		{
			if (!EqualityComparer<List<PickerItem>>.Default.Equals(amountsOptions, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.AmountsOptions);
				amountsOptions = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.AmountsOptions);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<ActionItem> ShopsOptions
	{
		get
		{
			return shopsOptions;
		}
		[MemberNotNull("shopsOptions")]
		set
		{
			if (!EqualityComparer<ObservableCollection<ActionItem>>.Default.Equals(shopsOptions, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ShopsOptions);
				shopsOptions = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ShopsOptions);
			}
		}
	}

	public ControlsViewModel(IControlsService controlsService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_controlsService = controlsService;
	}

	public async Task LoadInitialDataAsync(Account account)
	{
		CurrentAccount = account;
		await GetUserControlsAsync();
	}

	private async Task GetUserControlsAsync()
	{
		IControlsService controlsService = _controlsService;
		DataColibri<GetControlsResponse> dataColibri = await controlsService.GetAssignedControlsAsync(new GetControlsRequest
		{
			UserId = await SecureStorage.Default.GetAsync("Sub"),
			AccountNumber = CurrentAccount.AccountNumber
		});
		if (!dataColibri.Success || dataColibri.Data == null)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTS"), dataColibri.Errors.FirstOrDefault().Message ?? TextResourceProvider.GetCopy("MGTESTL2"), TextResourceProvider.GetCopy("BNTA"), null);
			await Navigation.PopToRootAsync();
		}
		else
		{
			SetAndConfigControlOptions(dataColibri.Data);
		}
	}

	private void SetAndConfigControlOptions(GetControlsResponse data)
	{
		_userControls = data.Controls;
		List<ControlResponse> list = data.Controls.Where((ControlResponse r) => r.TypeRuleId == 3).ToList();
		List<ControlResponse> list2 = data.Controls.Where((ControlResponse r) => r.TypeRuleId == 1).ToList();
		List<ControlResponse> list3 = data.Controls.Where((ControlResponse r) => r.TypeRuleId == 5).ToList();
		List<ControlResponse> list4 = data.Controls.Where((ControlResponse r) => r.TypeRuleId == 7).ToList();
		UseItInOptions = list.Select((ControlResponse r) => new PickerItem
		{
			Text = r.Detail,
			Data = r
		}).ToList();
		SchedulesOptions = list2.Select((ControlResponse r) => new PickerItem
		{
			Text = r.Detail,
			Data = r
		}).ToList();
		AmountsOptions = list3.Select((ControlResponse r) => new PickerItem
		{
			Text = r.Detail,
			Data = r
		}).ToList();
		ShopsOptions = new ObservableCollection<ActionItem>(list4.Select((ControlResponse r) => new ActionItem
		{
			Id = r.RuleControlId,
			Text = r.Name,
			ImageLeft = r.Icon,
			IsEnabled = (r.StatusControl == 1),
			Data = r
		}));
		UseItInSelectedOption = UseItInOptions.FirstOrDefault((PickerItem r) => r.Data != null && ((ControlResponse)r.Data).StatusControl == 1);
		ScheduleSelectedOption = SchedulesOptions.FirstOrDefault((PickerItem r) => r.Data != null && ((ControlResponse)r.Data).StatusControl == 1);
		AmountSelectedOption = AmountsOptions.FirstOrDefault((PickerItem r) => r.Data != null && ((ControlResponse)r.Data).StatusControl == 1);
	}

	private async Task SaveUserControlsAsync()
	{
		List<ControlRequest> modifiedControls = GetModifiedControls();
		IControlsService controlsService = _controlsService;
		BooleanColibriResponse booleanColibriResponse = await controlsService.UpdateControlsAsync(new UpdateControlsRequest
		{
			UserId = await SecureStorage.Default.GetAsync("Sub"),
			AccountNumber = CurrentAccount.AccountNumber,
			Controls = modifiedControls
		});
		if (booleanColibriResponse.Success)
		{
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("LBL_CHANGES_OK"));
			await Navigation.PopAsync();
		}
		else
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTS"), booleanColibriResponse.Errors.FirstOrDefault().Message ?? TextResourceProvider.GetCopy("MGTESTL2"), TextResourceProvider.GetCopy("BNTA"), null);
			await Navigation.PopToRootAsync();
		}
	}

	private List<ControlRequest> GetModifiedControls()
	{
		List<ControlRequest> currentControls = BuildCurrentControlsState();
		return GetChangedControls(currentControls);
	}

	private List<ControlRequest> BuildCurrentControlsState()
	{
		List<ControlRequest> list = new List<ControlRequest>();
		AddNationalityControls(list);
		AddScheduleControls(list);
		AddAmountControls(list);
		AddShopControls(list);
		return list;
	}

	private void AddNationalityControls(List<ControlRequest> currentControls)
	{
		ControlResponse controlResponse = UseItInSelectedOption?.Data as ControlResponse;
		foreach (PickerItem useItInOption in UseItInOptions)
		{
			ControlResponse controlResponse2 = (ControlResponse)useItInOption.Data;
			currentControls.Add(new ControlRequest
			{
				RuleControlId = controlResponse2.RuleControlId,
				StatusControl = ((controlResponse?.RuleControlId == controlResponse2.RuleControlId) ? 1 : 0),
				TypeRuleId = 3
			});
		}
	}

	private void AddScheduleControls(List<ControlRequest> currentControls)
	{
		ControlResponse controlResponse = ScheduleSelectedOption?.Data as ControlResponse;
		foreach (PickerItem schedulesOption in SchedulesOptions)
		{
			ControlResponse controlResponse2 = (ControlResponse)schedulesOption.Data;
			currentControls.Add(new ControlRequest
			{
				RuleControlId = controlResponse2.RuleControlId,
				StatusControl = ((controlResponse?.RuleControlId == controlResponse2.RuleControlId) ? 1 : 0),
				TypeRuleId = 1
			});
		}
	}

	private void AddAmountControls(List<ControlRequest> currentControls)
	{
		ControlResponse controlResponse = AmountSelectedOption?.Data as ControlResponse;
		foreach (PickerItem amountsOption in AmountsOptions)
		{
			ControlResponse controlResponse2 = (ControlResponse)amountsOption.Data;
			currentControls.Add(new ControlRequest
			{
				RuleControlId = controlResponse2.RuleControlId,
				StatusControl = ((controlResponse?.RuleControlId == controlResponse2.RuleControlId) ? 1 : 0),
				TypeRuleId = 5
			});
		}
	}

	private void AddShopControls(List<ControlRequest> currentControls)
	{
		foreach (ActionItem shopsOption in ShopsOptions)
		{
			ControlResponse controlResponse = (ControlResponse)shopsOption.Data;
			currentControls.Add(new ControlRequest
			{
				RuleControlId = controlResponse.RuleControlId,
				StatusControl = (shopsOption.IsEnabled ? 1 : 0),
				TypeRuleId = 7
			});
		}
	}

	private List<ControlRequest> GetChangedControls(List<ControlRequest> currentControls)
	{
		List<ControlRequest> list = new List<ControlRequest>();
		foreach (ControlRequest currentControl in currentControls)
		{
			ControlResponse controlResponse = _userControls.FirstOrDefault((ControlResponse c) => c.RuleControlId == currentControl.RuleControlId);
			if (controlResponse != null && controlResponse.StatusControl != currentControl.StatusControl)
			{
				list.Add(currentControl);
			}
		}
		return list;
	}
}
