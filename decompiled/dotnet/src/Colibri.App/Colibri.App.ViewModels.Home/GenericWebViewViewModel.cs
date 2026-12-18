using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Web;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home;

public class GenericWebViewViewModel : BaseViewModel, IQueryAttributable
{
	[ObservableProperty]
	private string url;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Url
	{
		get
		{
			return url;
		}
		[MemberNotNull("url")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(url, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Url);
				url = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Url);
			}
		}
	}

	public void ApplyQueryAttributes(IDictionary<string, object> query)
	{
		if (query.TryGetValue("Url", out var obj) && !string.IsNullOrWhiteSpace(obj?.ToString()))
		{
			Url = HttpUtility.UrlDecode(obj.ToString());
		}
	}
}
