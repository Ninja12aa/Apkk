using System;
using System.Collections.Generic;
using System.Linq;
using Colibri.App.AppResources.Themes;
using Colibri.App.Controls.DSystem.Contents;
using Colibri.App.Models.Controls;
using CommunityToolkit.Mvvm.Messaging;
using Controls.UserDialogs.Maui;
using Microsoft.Maui;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;

namespace Colibri.App.AppServices.Managers;

public class ThemeManager
{
	public delegate void ThemeChangedEventHandler(object sender, EventArgs e);

	private readonly ThemeManager _themeManager;

	private static readonly ThemeManager _instance = new ThemeManager();

	private const string ThemeKey = "theme";

	private const string PrevThemeKey = "previous-theme";

	private string _selectedTheme;

	private readonly Dictionary<string, ResourceDictionary> _themesMap = new Dictionary<string, ResourceDictionary>
	{
		["Default"] = new Default(),
		["Dark"] = new Dark()
	};

	public static ThemeManager Instance => _instance;

	public string SelectedTheme
	{
		get
		{
			return _selectedTheme;
		}
		set
		{
			if (_selectedTheme != value)
			{
				_selectedTheme = value;
				SelectedThemeChanged?.Invoke(_selectedTheme);
			}
		}
	}

	public event Action<string> SelectedThemeChanged;

	public ThemeManager()
	{
		_themeManager = this;
	}

	public void Initialize()
	{
		Application.Current.RequestedThemeChanged += OnRequestedThemeChanged;
		string text = Preferences.Default.Get<string>("theme", null);
		if (text == null && Application.Current.PlatformAppTheme == AppTheme.Dark)
		{
			text = "Dark";
		}
		SetTheme(text ?? "Default");
		ChangeColorsAlert();
	}

	private void OnRequestedThemeChanged(object sender, AppThemeChangedEventArgs e)
	{
		ApplyTheme(e.RequestedTheme);
	}

	private void ApplyTheme(AppTheme requestedTheme)
	{
		if (requestedTheme == AppTheme.Dark)
		{
			if (SelectedTheme != "Dark")
			{
				Preferences.Default.Set("previous-theme", SelectedTheme);
			}
			SetTheme("Dark");
		}
		else
		{
			string theme = Preferences.Default.Get("previous-theme", "Default");
			SetTheme(theme);
		}
		ChangeColorsAlert();
	}

	public void CheckAndApplyTheme()
	{
		AppTheme platformAppTheme = Application.Current.PlatformAppTheme;
		if ((platformAppTheme == AppTheme.Dark && SelectedTheme != "Dark") || (platformAppTheme == AppTheme.Light && SelectedTheme != "Default"))
		{
			ApplyTheme(platformAppTheme);
		}
	}

	public static void ClearAndReloadResources()
	{
		List<ResourceDictionary> list = new List<ResourceDictionary>(Application.Current.Resources.MergedDictionaries);
		Application.Current.Resources.MergedDictionaries.Clear();
		foreach (ResourceDictionary item in list)
		{
			Application.Current.Resources.MergedDictionaries.Add(item);
		}
	}

	public void SetTheme(string themeName)
	{
		if (!(_selectedTheme == themeName))
		{
			Console.WriteLine("[ThemeManager] SetTheme called: " + themeName);
			ResourceDictionary resourceDictionary = _themesMap[themeName];
			ICollection<ResourceDictionary> mergedDictionaries = Application.Current.Resources.MergedDictionaries;
			ResourceDictionary resourceDictionary2 = mergedDictionaries.FirstOrDefault((ResourceDictionary d) => d is Default || d is Dark);
			if (resourceDictionary2 != null)
			{
				mergedDictionaries.Remove(resourceDictionary2);
			}
			mergedDictionaries.Add(resourceDictionary);
			SelectedTheme = themeName;
			Preferences.Default.Set("theme", themeName);
			Console.WriteLine("[ThemeManager] Sending ThemeFlag message: " + themeName);
			WeakReferenceMessenger.Default.Send(new ThemeFlag(themeName));
			Console.WriteLine("[ThemeManager] ThemeFlag message sent!");
		}
	}

	public static void UpdateStyles(Page page)
	{
		if (!(page is ContentPage { Content: var content }) || !(content is Layout layout))
		{
			return;
		}
		foreach (IView child in layout.Children)
		{
			if (child is View view)
			{
				view.Style = null;
			}
		}
	}

	public static ResourceDictionary GetCurrentDictionary()
	{
		if (Application.Current.PlatformAppTheme == AppTheme.Dark)
		{
			return Application.Current.Resources.MergedDictionaries.FirstOrDefault((ResourceDictionary d) => d is Dark);
		}
		return Application.Current.Resources.MergedDictionaries.FirstOrDefault((ResourceDictionary d) => d is Default);
	}

	private void ChangeColorsAlert()
	{
		if (AppInfo.RequestedTheme.Equals(AppTheme.Dark))
		{
			_themeManager.SetTheme("Dark");
			AlertConfig.DefaultBackgroundColor = ColorResources.DefaultLight90;
			AlertConfig.DefaultMessageColor = ColorResources.DefaultDark100;
			AlertConfig.DefaultPositiveButtonTextColor = ColorResources.DefaultDark100;
			AlertConfig.DefaultTitleColor = ColorResources.DefaultDark100;
			ConfirmConfig.DefaultBackgroundColor = ColorResources.DefaultLight90;
			ConfirmConfig.DefaultMessageColor = ColorResources.DefaultDark100;
			ConfirmConfig.DefaultPositiveButtonTextColor = ColorResources.DefaultDark100;
			ConfirmConfig.DefaultNegativeButtonTextColor = ColorResources.DefaultDark100;
			ConfirmConfig.DefaultTitleColor = ColorResources.DefaultDark100;
		}
		else
		{
			_themeManager.SetTheme("Default");
			AlertConfig.DefaultBackgroundColor = ColorResources.DefaultDark90;
			AlertConfig.DefaultMessageColor = ColorResources.DefaultLight100;
			AlertConfig.DefaultPositiveButtonTextColor = ColorResources.PrimaryLight100;
			AlertConfig.DefaultTitleColor = ColorResources.DefaultLight100;
			ConfirmConfig.DefaultBackgroundColor = ColorResources.DefaultDark90;
			ConfirmConfig.DefaultMessageColor = ColorResources.DefaultLight100;
			ConfirmConfig.DefaultPositiveButtonTextColor = ColorResources.PrimaryLight100;
			ConfirmConfig.DefaultNegativeButtonTextColor = ColorResources.PrimaryLight100;
			ConfirmConfig.DefaultTitleColor = ColorResources.DefaultLight100;
		}
	}
}
