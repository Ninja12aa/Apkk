using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Controls;
using Colibri.App.ViewModels.Home.Home;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Home.Home;

[XamlFilePath("Features/Home/Home/ChangeNIPPage.xaml")]
public class ChangeNIPPage : BasePage
{
	private ChangeNipPageViewModel _viewModelChangeNip;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Colibri.App.Controls.HybridWebView hwvChnageNIP;

	public ChangeNIPPage(ChangeNipPageViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		_viewModelChangeNip = vm;
		hwvChnageNIP.BindingContext = _viewModelChangeNip;
		hwvChnageNIP.JavaScriptAction += WebView_JavaScriptAction;
		BindingContext = _viewModelChangeNip;
	}

	private void WebView_JavaScriptAction(object sender, JavaScriptActionEventArgs e)
	{
		try
		{
			Dispatcher.Dispatch(async () =>
			{
				_logService.LogInformation("WebView_JavaScriptAction", "Evento recibido: " + e.Payload);
				await _viewModelChangeNip.HandleEventResponseFromSCAsync(e.Payload);
			});
		}
		catch (Exception exception)
		{
			_logService.LogError("WebView_JavaScriptAction", exception);
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("hwvChnageNIP")]
	private void InitializeComponent()
	{
		CustomNavBar customNavBar = new CustomNavBar();
		BindingExtension bindingExtension = new BindingExtension();
		Colibri.App.Controls.HybridWebView hybridWebView = new Colibri.App.Controls.HybridWebView();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		ScrollView scrollView = new ScrollView();
		Grid grid = new Grid();
		ChangeNIPPage changeNIPPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(changeNIPPage = this) ?? new NameScope());
		NameScope.SetNameScope(changeNIPPage, nameScope);
		grid.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		hybridWebView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("hwvChnageNIP", (object)hybridWebView);
		if (hybridWebView.StyleId == null)
		{
			hybridWebView.StyleId = "hwvChnageNIP";
		}
		hwvChnageNIP = hybridWebView;
		changeNIPPage.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		changeNIPPage.SetValue(Page.TitleProperty, "Cambio de NIP");
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		scrollView.SetValue(VisualElement.BackgroundColorProperty, Colors.White);
		verticalStackLayout.SetValue(Element.AutomationIdProperty, "ChangeNipPage");
		hybridWebView.SetValue(View.MarginProperty, new Thickness(18.0));
		hybridWebView.SetValue(VisualElement.HeightRequestProperty, 250.0);
		bindingExtension.Path = "Source";
		bindingExtension.TypedBinding = new TypedBinding<ChangeNipPageViewModel, WebViewSource>((ChangeNipPageViewModel P_0) => (P_0 != null) ? (P_0.Source, true) : default((WebViewSource, bool)), (ChangeNipPageViewModel P_0, WebViewSource P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Source = P_1;
			}
		}, new Tuple<Func<ChangeNipPageViewModel, object>, string>[1]
		{
			new Tuple<Func<ChangeNipPageViewModel, object>, string>((ChangeNipPageViewModel P_0) => P_0, "Source")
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
		hybridWebView.SetBinding(Colibri.App.Controls.HybridWebView.SourceProperty, typedBinding);
		hybridWebView.SetValue(Element.AutomationIdProperty, "WVSecureComponent-ChangeNip");
		verticalStackLayout.Children.Add(hybridWebView);
		scrollView.Content = verticalStackLayout;
		grid.Children.Add(scrollView);
		changeNIPPage.SetValue(ContentPage.ContentProperty, grid);
	}
}
