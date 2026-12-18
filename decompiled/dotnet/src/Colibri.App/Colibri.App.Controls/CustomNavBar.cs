using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Threading;
using System.Windows.Input;
using Colibri.App.Controls.Converters;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls;

[XamlFilePath("Controls/CustomNavBar.xaml")]
public class CustomNavBar : ContentView
{
	private static readonly SemaphoreSlim _navigationSemaphore = new SemaphoreSlim(1, 1);

	public static readonly BindableProperty TitleProperty = BindableProperty.Create("Title", typeof(string), typeof(CustomNavBar), string.Empty);

	public static readonly BindableProperty IsBackButtonVisibleProperty = BindableProperty.Create("IsBackButtonVisible", typeof(bool), typeof(CustomNavBar), true);

	public static readonly BindableProperty NavBarBackgroundColorProperty = BindableProperty.Create("NavBarBackgroundColor", typeof(Color), typeof(CustomNavBar), (Color)Application.Current.Resources["Background"]);

	public static readonly BindableProperty BackButtonCommandProperty = BindableProperty.Create("BackButtonCommand", typeof(ICommand), typeof(CustomNavBar), null, BindingMode.OneWay, null, null, null, null, (BindableObject bindable) => new Command(async () =>
	{
		if (!(await _navigationSemaphore.WaitAsync(0)))
		{
			return;
		}
		try
		{
			if (Shell.Current?.Navigation?.NavigationStack != null)
			{
				IReadOnlyList<Page> navigationStack = Shell.Current.Navigation.NavigationStack;
				if (navigationStack != null && navigationStack.Count > 1)
				{
					await Shell.Current.Navigation.PopAsync();
				}
			}
		}
		catch (Exception ex)
		{
			Console.WriteLine("BackButtonCommand Exception: " + ex.StackTrace);
		}
		finally
		{
			_navigationSemaphore.Release();
		}
	}));

	public static readonly BindableProperty RightButtonIconProperty = BindableProperty.Create("RightButtonIcon", typeof(string), typeof(CustomNavBar), string.Empty);

	public static readonly BindableProperty IsRightButtonVisibleProperty = BindableProperty.Create("IsRightButtonVisible", typeof(bool), typeof(CustomNavBar), false);

	public static readonly BindableProperty RightButtonCommandProperty = BindableProperty.Create("RightButtonCommand", typeof(ICommand), typeof(CustomNavBar));

	public string Title
	{
		get
		{
			return (string)GetValue(TitleProperty);
		}
		set
		{
			SetValue(TitleProperty, value);
		}
	}

	public bool IsBackButtonVisible
	{
		get
		{
			return (bool)GetValue(IsBackButtonVisibleProperty);
		}
		set
		{
			SetValue(IsBackButtonVisibleProperty, value);
		}
	}

	public Color NavBarBackgroundColor
	{
		get
		{
			return (Color)GetValue(NavBarBackgroundColorProperty);
		}
		set
		{
			SetValue(NavBarBackgroundColorProperty, value);
		}
	}

	public ICommand BackButtonCommand
	{
		get
		{
			return (ICommand)GetValue(BackButtonCommandProperty);
		}
		set
		{
			SetValue(BackButtonCommandProperty, value);
		}
	}

	public string RightButtonIcon
	{
		get
		{
			return (string)GetValue(RightButtonIconProperty);
		}
		set
		{
			SetValue(RightButtonIconProperty, value);
		}
	}

	public bool IsRightButtonVisible
	{
		get
		{
			return (bool)GetValue(IsRightButtonVisibleProperty);
		}
		set
		{
			SetValue(IsRightButtonVisibleProperty, value);
		}
	}

	public ICommand RightButtonCommand
	{
		get
		{
			return (ICommand)GetValue(RightButtonCommandProperty);
		}
		set
		{
			SetValue(RightButtonCommandProperty, value);
		}
	}

	public CustomNavBar()
	{
		InitializeComponent();
		BindingContext = this;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		StringToFontAwesomeIconConverter stringToFontAwesomeIconConverter = new StringToFontAwesomeIconConverter();
		BindingExtension bindingExtension = new BindingExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		string value = "\uf053";
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		FontImageSource fontImageSource = new FontImageSource();
		ImageButton imageButton = new ImageButton();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		Microsoft.Maui.Controls.Label label = new Microsoft.Maui.Controls.Label();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		FontImageSource fontImageSource2 = new FontImageSource();
		ImageButton imageButton2 = new ImageButton();
		StackLayout stackLayout = new StackLayout();
		Grid grid = new Grid();
		CustomNavBar customNavBar;
		NameScope value2 = (NameScope)(NameScope.GetNameScope(customNavBar = this) ?? new NameScope());
		NameScope.SetNameScope(customNavBar, value2);
		grid.transientNamescope = value2;
		imageButton.transientNamescope = value2;
		fontImageSource.transientNamescope = value2;
		label.transientNamescope = value2;
		stackLayout.transientNamescope = value2;
		imageButton2.transientNamescope = value2;
		fontImageSource2.transientNamescope = value2;
		customNavBar.SetValue(VisualElement.HeightRequestProperty, 56.0);
		customNavBar.Resources.Add("stringToFontAwesomeIconConverter", stringToFontAwesomeIconConverter);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(12.0, 0.0));
		imageButton.SetValue(Grid.ColumnProperty, 0);
		bindingExtension.Path = "IsBackButtonVisible";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
		xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xamlServiceProvider.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(CustomNavBar).Assembly));
		BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		imageButton.SetBinding(VisualElement.IsVisibleProperty, binding);
		bindingExtension2.Path = "BackButtonCommand";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
		xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver2.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver2.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xamlServiceProvider2.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver2, typeof(CustomNavBar).Assembly));
		BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		imageButton.SetBinding(ImageButton.CommandProperty, binding2);
		imageButton.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		imageButton.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		imageButton.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		imageButton.SetValue(VisualElement.HeightRequestProperty, 24.0);
		imageButton.SetValue(VisualElement.WidthRequestProperty, 24.0);
		fontImageSource.SetValue(FontImageSource.GlyphProperty, value);
		fontImageSource.SetValue(FontImageSource.FontFamilyProperty, "FASolid");
		dynamicResourceExtension.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 21)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)fontImageSource).SetDynamicResource(FontImageSource.ColorProperty, dynamicResource.Key);
		imageButton.SetValue(ImageButton.SourceProperty, fontImageSource);
		grid.Children.Add(imageButton);
		label.SetValue(Grid.ColumnProperty, 1);
		bindingExtension3.Path = "Title";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
		xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver3.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver3.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xamlServiceProvider4.Add(typeFromHandle3, new XamlTypeResolver(xmlNamespaceResolver3, typeof(CustomNavBar).Assembly));
		BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension3).ProvideValue((IServiceProvider)xamlServiceProvider4);
		label.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, binding3);
		dynamicResourceExtension2.Key = "Default80";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(38, 13)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource2.Key);
		label.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 18.0);
		label.SetValue(View.MarginProperty, new Thickness(0.0));
		label.SetValue(Microsoft.Maui.Controls.Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		grid.Children.Add(label);
		stackLayout.SetValue(Grid.ColumnProperty, 2);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Horizontal);
		stackLayout.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		stackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension4.Path = "IsRightButtonVisible";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver4 = new XmlNamespaceResolver();
		xmlNamespaceResolver4.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver4.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver4.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver4.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xamlServiceProvider6.Add(typeFromHandle4, new XamlTypeResolver(xmlNamespaceResolver4, typeof(CustomNavBar).Assembly));
		BindingBase binding4 = ((IMarkupExtension<BindingBase>)bindingExtension4).ProvideValue((IServiceProvider)xamlServiceProvider6);
		imageButton2.SetBinding(VisualElement.IsVisibleProperty, binding4);
		bindingExtension5.Path = "RightButtonCommand";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		Type? typeFromHandle5 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver5 = new XmlNamespaceResolver();
		xmlNamespaceResolver5.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver5.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver5.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver5.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xamlServiceProvider7.Add(typeFromHandle5, new XamlTypeResolver(xmlNamespaceResolver5, typeof(CustomNavBar).Assembly));
		BindingBase binding5 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider7);
		imageButton2.SetBinding(ImageButton.CommandProperty, binding5);
		imageButton2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		imageButton2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		imageButton2.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		imageButton2.SetValue(VisualElement.HeightRequestProperty, 24.0);
		imageButton2.SetValue(VisualElement.WidthRequestProperty, 24.0);
		fontImageSource2.SetValue(FontImageSource.FontFamilyProperty, "FASolid");
		staticResourceExtension.Key = "stringToFontAwesomeIconConverter";
		bindingExtension6.Converter = stringToFontAwesomeIconConverter;
		bindingExtension6.Path = "RightButtonIcon";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		Type? typeFromHandle6 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver6 = new XmlNamespaceResolver();
		xmlNamespaceResolver6.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver6.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver6.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver6.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xamlServiceProvider8.Add(typeFromHandle6, new XamlTypeResolver(xmlNamespaceResolver6, typeof(CustomNavBar).Assembly));
		BindingBase binding6 = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider8);
		fontImageSource2.SetBinding(FontImageSource.GlyphProperty, binding6);
		dynamicResourceExtension3.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(64, 25)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)fontImageSource2).SetDynamicResource(FontImageSource.ColorProperty, dynamicResource3.Key);
		imageButton2.SetValue(ImageButton.SourceProperty, fontImageSource2);
		stackLayout.Children.Add(imageButton2);
		grid.Children.Add(stackLayout);
		customNavBar.SetValue(ContentView.ContentProperty, grid);
	}
}
