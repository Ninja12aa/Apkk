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

[XamlFilePath("Features/Home/Home/ShowPinOfflinePage.xaml")]
public class ShowPinOfflinePage : BasePage
{
	private ShowPinOfflineViewModel _viewModelShowPin;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Colibri.App.Controls.HybridWebView hwvShowPin;

	public ShowPinOfflinePage(ShowPinOfflineViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		_viewModelShowPin = vm;
		hwvShowPin.BindingContext = _viewModelShowPin;
		hwvShowPin.JavaScriptAction += WebView_JavaScriptAction;
		BindingContext = _viewModelShowPin;
	}

	private void WebView_JavaScriptAction(object sender, JavaScriptActionEventArgs e)
	{
		try
		{
			Dispatcher.Dispatch(async () =>
			{
				_logService.LogInformation("WebView_JavaScriptAction", "Evento recibido: " + e.Payload);
				await _viewModelShowPin.HandleEventResponseFromScAsync(e.Payload);
			});
		}
		catch (Exception exception)
		{
			_logService.LogError("WebView_JavaScriptAction", exception);
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("hwvShowPin")]
	private void InitializeComponent()
	{
		CustomNavBar customNavBar = new CustomNavBar();
		BindingExtension bindingExtension = new BindingExtension();
		Colibri.App.Controls.HybridWebView hybridWebView = new Colibri.App.Controls.HybridWebView();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		ScrollView scrollView = new ScrollView();
		Grid grid = new Grid();
		ShowPinOfflinePage showPinOfflinePage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(showPinOfflinePage = this) ?? new NameScope());
		NameScope.SetNameScope(showPinOfflinePage, nameScope);
		grid.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		hybridWebView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("hwvShowPin", (object)hybridWebView);
		if (hybridWebView.StyleId == null)
		{
			hybridWebView.StyleId = "hwvShowPin";
		}
		hwvShowPin = hybridWebView;
		showPinOfflinePage.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		showPinOfflinePage.SetValue(Page.TitleProperty, "Ver PIN");
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		scrollView.SetValue(VisualElement.BackgroundColorProperty, Colors.White);
		verticalStackLayout.SetValue(Element.AutomationIdProperty, "ShowPinOfflinePage");
		hybridWebView.SetValue(View.MarginProperty, new Thickness(18.0));
		hybridWebView.SetValue(VisualElement.HeightRequestProperty, 250.0);
		bindingExtension.Path = "Source";
		bindingExtension.TypedBinding = new TypedBinding<ShowPinOfflineViewModel, WebViewSource>((ShowPinOfflineViewModel P_0) => (P_0 != null) ? (P_0.Source, true) : default((WebViewSource, bool)), (ShowPinOfflineViewModel P_0, WebViewSource P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Source = P_1;
			}
		}, new Tuple<Func<ShowPinOfflineViewModel, object>, string>[1]
		{
			new Tuple<Func<ShowPinOfflineViewModel, object>, string>((ShowPinOfflineViewModel P_0) => P_0, "Source")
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
		hybridWebView.SetValue(Element.AutomationIdProperty, "WVSecureComponent-ShowPin");
		verticalStackLayout.Children.Add(hybridWebView);
		scrollView.Content = verticalStackLayout;
		grid.Children.Add(scrollView);
		showPinOfflinePage.SetValue(ContentPage.ContentProperty, grid);
	}
}
