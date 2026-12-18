using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Controls;
using Colibri.App.ViewModels.Home;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Home;

[XamlFilePath("Features/Home/GenericWebViewPage.xaml")]
public class GenericWebViewPage : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private WebView hwvGenericWebView;

	public GenericWebViewPage(GenericWebViewViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	protected override void OnAppearing()
	{
		base.OnAppearing();
		if (BindingContext is GenericWebViewViewModel genericWebViewViewModel && !string.IsNullOrEmpty(genericWebViewViewModel.Url))
		{
			hwvGenericWebView.Source = genericWebViewViewModel.Url;
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("hwvGenericWebView")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		CustomNavBar customNavBar = new CustomNavBar();
		BindingExtension bindingExtension = new BindingExtension();
		WebView webView = new WebView();
		Grid grid = new Grid();
		GenericWebViewPage genericWebViewPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(genericWebViewPage = this) ?? new NameScope());
		NameScope.SetNameScope(genericWebViewPage, nameScope);
		grid.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		webView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("hwvGenericWebView", (object)webView);
		if (webView.StyleId == null)
		{
			webView.StyleId = "hwvGenericWebView";
		}
		hwvGenericWebView = webView;
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(11, 45)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)customNavBar).SetDynamicResource(CustomNavBar.NavBarBackgroundColorProperty, dynamicResource.Key);
		grid.Children.Add(customNavBar);
		webView.SetValue(Grid.RowProperty, 1);
		bindingExtension.Path = "Url";
		bindingExtension.TypedBinding = new TypedBinding<GenericWebViewViewModel, string>((GenericWebViewViewModel P_0) => (P_0 != null) ? (P_0.Url, true) : default((string, bool)), (GenericWebViewViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Url = P_1;
			}
		}, new Tuple<Func<GenericWebViewViewModel, object>, string>[1]
		{
			new Tuple<Func<GenericWebViewViewModel, object>, string>((GenericWebViewViewModel P_0) => P_0, "Url")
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
		webView.SetBinding(WebView.SourceProperty, typedBinding);
		webView.SetValue(VisualElement.BackgroundColorProperty, Colors.White);
		webView.SetValue(Element.AutomationIdProperty, "GenericWebView-Page");
		grid.Children.Add(webView);
		genericWebViewPage.SetValue(ContentPage.ContentProperty, grid);
	}
}
