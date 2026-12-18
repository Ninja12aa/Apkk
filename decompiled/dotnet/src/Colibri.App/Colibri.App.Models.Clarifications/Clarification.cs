using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Clarifications;

public class Clarification : ObservableObject
{
	[ObservableProperty]
	private TypeOfClarification clarificationType;

	[ObservableProperty]
	private string reason;

	[ObservableProperty]
	private string folio;

	[ObservableProperty]
	private string cardNumber;

	public Movement Movement { get; set; }

	public Account Account { get; set; }

	public List<Movement> DuplicateMovements { get; set; }

	public ProcessStatus ProcessStatus { get; set; }

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public TypeOfClarification ClarificationType
	{
		get
		{
			return clarificationType;
		}
		set
		{
			if (!EqualityComparer<TypeOfClarification>.Default.Equals(clarificationType, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ClarificationType);
				clarificationType = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ClarificationType);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Reason
	{
		get
		{
			return reason;
		}
		[MemberNotNull("reason")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(reason, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Reason);
				reason = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Reason);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Folio
	{
		get
		{
			return folio;
		}
		[MemberNotNull("folio")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(folio, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Folio);
				folio = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Folio);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CardNumber
	{
		get
		{
			return cardNumber;
		}
		[MemberNotNull("cardNumber")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(cardNumber, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CardNumber);
				cardNumber = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CardNumber);
			}
		}
	}
}
