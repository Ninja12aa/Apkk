using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Transfer;

public class Transaction : ObservableObject
{
	[ObservableProperty]
	private TransferItem origin;

	[ObservableProperty]
	private TransferItem destination;

	[ObservableProperty]
	private string amountFmt;

	[ObservableProperty]
	private string concept;

	[ObservableProperty]
	private string dateFmt;

	public decimal Amount { get; set; }

	public VerificationType VerificationType { get; set; }

	public DestinationAccount? DestinationAccountData { get; set; }

	public ProcessStatus TransactionStatus { get; set; }

	public int[] SecurityTypesIds { get; set; } = Array.Empty<int>();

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
	public string AmountFmt
	{
		get
		{
			return amountFmt;
		}
		[MemberNotNull("amountFmt")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(amountFmt, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.AmountFmt);
				amountFmt = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.AmountFmt);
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
	public string DateFmt
	{
		get
		{
			return dateFmt;
		}
		[MemberNotNull("dateFmt")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(dateFmt, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DateFmt);
				dateFmt = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DateFmt);
			}
		}
	}
}
