using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Home;

public class CardOpStatus : ObservableObject
{
	[ObservableProperty]
	private bool? cardStatus;

	[ObservableProperty]
	private string cardStatusDescriptionAction;

	[ObservableProperty]
	private bool isLoaded;

	[ObservableProperty]
	private bool canChangeCardStatus;

	[ObservableProperty]
	private bool cardStatusVisibility;

	[ObservableProperty]
	private NotAvailable isNotAvailable;

	[ObservableProperty]
	private StatusLoadedObject statusLoadedObject;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool? CardStatus
	{
		get
		{
			return cardStatus;
		}
		set
		{
			if (!EqualityComparer<bool?>.Default.Equals(cardStatus, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CardStatus);
				cardStatus = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CardStatus);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CardStatusDescriptionAction
	{
		get
		{
			return cardStatusDescriptionAction;
		}
		[MemberNotNull("cardStatusDescriptionAction")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(cardStatusDescriptionAction, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CardStatusDescriptionAction);
				cardStatusDescriptionAction = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CardStatusDescriptionAction);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsLoaded
	{
		get
		{
			return isLoaded;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isLoaded, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsLoaded);
				isLoaded = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsLoaded);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CanChangeCardStatus
	{
		get
		{
			return canChangeCardStatus;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(canChangeCardStatus, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CanChangeCardStatus);
				canChangeCardStatus = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CanChangeCardStatus);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CardStatusVisibility
	{
		get
		{
			return cardStatusVisibility;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(cardStatusVisibility, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CardStatusVisibility);
				cardStatusVisibility = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CardStatusVisibility);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public NotAvailable IsNotAvailable
	{
		get
		{
			return isNotAvailable;
		}
		[MemberNotNull("isNotAvailable")]
		set
		{
			if (!EqualityComparer<NotAvailable>.Default.Equals(isNotAvailable, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsNotAvailable);
				isNotAvailable = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsNotAvailable);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public StatusLoadedObject StatusLoadedObject
	{
		get
		{
			return statusLoadedObject;
		}
		set
		{
			if (!EqualityComparer<StatusLoadedObject>.Default.Equals(statusLoadedObject, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.StatusLoadedObject);
				statusLoadedObject = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.StatusLoadedObject);
			}
		}
	}

	public CardOpStatus(bool notAvailable = false)
	{
		if (notAvailable)
		{
			CardOpStatusNotAvailable();
		}
	}

	public void CardOpStatusUpdated(bool? value)
	{
		if (!value.HasValue)
		{
			CardStatus = null;
			CardStatusDescriptionAction = TextResourceProvider.GetCopy("LBTCSDE");
			IsLoaded = false;
			StatusLoadedObject = StatusLoadedObject.Loading;
		}
		else
		{
			CardStatus = value.Value;
			CardStatusDescriptionAction = (value.Value ? TextResourceProvider.GetCopy("LBTDC") : TextResourceProvider.GetCopy("LBTCSDE"));
			IsLoaded = true;
			StatusLoadedObject = (CardStatusVisibility ? StatusLoadedObject.IsLoadedAndAvailable : StatusLoadedObject.IsNotVisible);
		}
	}

	private void CardOpStatusNotAvailable()
	{
		CardStatusDescriptionAction = TextResourceProvider.GetCopy("LBTCSDE");
		IsNotAvailable = new NotAvailable
		{
			Value = true,
			Description = TextResourceProvider.GetCopy("MGTNA")
		};
		CardStatus = null;
		CardStatusDescriptionAction = TextResourceProvider.GetCopy("MGTADC");
		IsLoaded = true;
		StatusLoadedObject = StatusLoadedObject.IsLoadedAndNotAvailable;
	}
}
