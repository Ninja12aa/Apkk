using System;
using System.CodeDom.Compiler;
using Colibri.App.AppServices.Managers;
using Colibri.App.ViewModels.Auth;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Auth;

[XamlFilePath("Features/Auth/LoginPage.xaml")]
public class LoginPage : BasePage
{
	private readonly ThemeManager _themeManager = new ThemeManager();

	public LoginPage(LoginPageViewModel vm)
	{
		InitializeComponent();
		_themeManager.SelectedThemeChanged += (string selectedTheme) =>
		{
			ThemeManager.UpdateStyles(this);
		};
		HideNavBar();
		HideTabBar();
		BindingContext = vm;
	}

	protected override void OnAppearing()
	{
		base.OnAppearing();
		ThemeManager.UpdateStyles(this);
	}

	protected override bool OnBackButtonPressed()
	{
		return true;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		Image image = new Image();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		Button button2 = new Button();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label = new Label();
		Grid grid = new Grid();
		ScrollView scrollView = new ScrollView();
		LoginPage loginPage;
		NameScope value = (NameScope)(NameScope.GetNameScope(loginPage = this) ?? new NameScope());
		NameScope.SetNameScope(loginPage, value);
		scrollView.transientNamescope = value;
		grid.transientNamescope = value;
		image.transientNamescope = value;
		button.transientNamescope = value;
		button2.transientNamescope = value;
		label.transientNamescope = value;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)loginPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid.SetValue(View.MarginProperty, new Thickness(18.0));
		image.SetValue(Grid.RowProperty, 0);
		bindingExtension.Path = "ImageLogo";
		bindingExtension.TypedBinding = new TypedBinding<LoginPageViewModel, string>((LoginPageViewModel P_0) => (P_0 != null) ? (P_0.ImageLogo, true) : default((string, bool)), (LoginPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ImageLogo = P_1;
			}
		}, new Tuple<Func<LoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<LoginPageViewModel, object>, string>((LoginPageViewModel P_0) => P_0, "ImageLogo")
		});
		bindingExtension.TypedBinding.Mode = bindingExtension.Mode;
		bindingExtension.TypedBinding.Converter = bindingExtension.Converter;
		bindingExtension.TypedBinding.ConverterParameter = bindingExtension.ConverterParameter;
		bindingExtension.TypedBinding.StringFormat = bindingExtension.StringFormat;
		bindingExtension.TypedBinding.Source = bindingExtension.Source;
		bindingExtension.TypedBinding.UpdateSourceEventName = bindingExtension.UpdateSourceEventName;
		bindingExtension.TypedBinding.FallbackValue = bindingExtension.FallbackValue;
		bindingExtension.TypedBinding.TargetNullValue = bindingExtension.TargetNullValue;
		BindingBase typedBinding = bindingExtension.TypedBinding;
		image.SetBinding(Image.SourceProperty, typedBinding);
		image.SetValue(VisualElement.HeightRequestProperty, 70.0);
		grid.Children.Add(image);
		button.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension2.Key = "BNTSS";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(22, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource2.Key);
		dynamicResourceExtension3.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(23, 17)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource3.Key);
		bindingExtension2.Path = "LogInCommand";
		bindingExtension2.TypedBinding = new TypedBinding<LoginPageViewModel, IAsyncRelayCommand>((LoginPageViewModel P_0) => (P_0 != null) ? (P_0.LogInCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<LoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<LoginPageViewModel, object>, string>((LoginPageViewModel P_0) => P_0, "LogInCommand")
		});
		bindingExtension2.TypedBinding.Mode = bindingExtension2.Mode;
		bindingExtension2.TypedBinding.Converter = bindingExtension2.Converter;
		bindingExtension2.TypedBinding.ConverterParameter = bindingExtension2.ConverterParameter;
		bindingExtension2.TypedBinding.StringFormat = bindingExtension2.StringFormat;
		bindingExtension2.TypedBinding.Source = bindingExtension2.Source;
		bindingExtension2.TypedBinding.UpdateSourceEventName = bindingExtension2.UpdateSourceEventName;
		bindingExtension2.TypedBinding.FallbackValue = bindingExtension2.FallbackValue;
		bindingExtension2.TypedBinding.TargetNullValue = bindingExtension2.TargetNullValue;
		BindingBase typedBinding2 = bindingExtension2.TypedBinding;
		button.SetBinding(Button.CommandProperty, typedBinding2);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 18.0, 0.0, 0.0));
		button.SetValue(Element.AutomationIdProperty, "BtnSignIn-Login");
		grid.Children.Add(button);
		button2.SetValue(Grid.RowProperty, 2);
		dynamicResourceExtension4.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(31, 17)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource4.Key);
		dynamicResourceExtension5.Key = "BNTRH";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(32, 17)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource5.Key);
		bindingExtension3.Path = "RegisterCommand";
		bindingExtension3.TypedBinding = new TypedBinding<LoginPageViewModel, IAsyncRelayCommand>((LoginPageViewModel P_0) => (P_0 != null) ? (P_0.RegisterCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<LoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<LoginPageViewModel, object>, string>((LoginPageViewModel P_0) => P_0, "RegisterCommand")
		});
		bindingExtension3.TypedBinding.Mode = bindingExtension3.Mode;
		bindingExtension3.TypedBinding.Converter = bindingExtension3.Converter;
		bindingExtension3.TypedBinding.ConverterParameter = bindingExtension3.ConverterParameter;
		bindingExtension3.TypedBinding.StringFormat = bindingExtension3.StringFormat;
		bindingExtension3.TypedBinding.Source = bindingExtension3.Source;
		bindingExtension3.TypedBinding.UpdateSourceEventName = bindingExtension3.UpdateSourceEventName;
		bindingExtension3.TypedBinding.FallbackValue = bindingExtension3.FallbackValue;
		bindingExtension3.TypedBinding.TargetNullValue = bindingExtension3.TargetNullValue;
		BindingBase typedBinding3 = bindingExtension3.TypedBinding;
		button2.SetBinding(Button.CommandProperty, typedBinding3);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 18.0, 0.0, 0.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnRegister-Login");
		grid.Children.Add(button2);
		label.SetValue(Grid.RowProperty, 3);
		bindingExtension4.Path = "VersionApp";
		bindingExtension4.TypedBinding = new TypedBinding<LoginPageViewModel, string>((LoginPageViewModel P_0) => (P_0 != null) ? (P_0.VersionApp, true) : default((string, bool)), (LoginPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.VersionApp = P_1;
			}
		}, new Tuple<Func<LoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<LoginPageViewModel, object>, string>((LoginPageViewModel P_0) => P_0, "VersionApp")
		});
		bindingExtension4.TypedBinding.Mode = bindingExtension4.Mode;
		bindingExtension4.TypedBinding.Converter = bindingExtension4.Converter;
		bindingExtension4.TypedBinding.ConverterParameter = bindingExtension4.ConverterParameter;
		bindingExtension4.TypedBinding.StringFormat = bindingExtension4.StringFormat;
		bindingExtension4.TypedBinding.Source = bindingExtension4.Source;
		bindingExtension4.TypedBinding.UpdateSourceEventName = bindingExtension4.UpdateSourceEventName;
		bindingExtension4.TypedBinding.FallbackValue = bindingExtension4.FallbackValue;
		bindingExtension4.TypedBinding.TargetNullValue = bindingExtension4.TargetNullValue;
		BindingBase typedBinding4 = bindingExtension4.TypedBinding;
		label.SetBinding(Label.TextProperty, typedBinding4);
		dynamicResourceExtension6.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(40, 17)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label.SetValue(Label.FontSizeProperty, 14.0);
		label.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.MarginProperty, new Thickness(0.0, 36.0, 0.0, 0.0));
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.End);
		grid.Children.Add(label);
		scrollView.Content = grid;
		loginPage.SetValue(ContentPage.ContentProperty, scrollView);
	}
}
