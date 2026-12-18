using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Controls;
using Colibri.App.ViewModels.Home.Menu;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Home.Menu;

[XamlFilePath("Features/Home/Menu/ChatIntercomPage.xaml")]
public class ChatIntercomPage : BasePage
{
	private readonly ChatIntercomPageViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Colibri.App.Controls.HybridWebView webViewChat;

	public ChatIntercomPage(ChatIntercomPageViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		_vm = vm;
		BindingContext = vm;
	}

	protected override async void OnAppearing()
	{
		base.OnAppearing();
		await _vm.ReloadSourceAsync();
		webViewChat.Source = _vm.SourceIntercom;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("webViewChat")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		CustomNavBar customNavBar = new CustomNavBar();
		BindingExtension bindingExtension = new BindingExtension();
		Colibri.App.Controls.HybridWebView hybridWebView = new Colibri.App.Controls.HybridWebView();
		Grid grid = new Grid();
		ChatIntercomPage chatIntercomPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(chatIntercomPage = this) ?? new NameScope());
		NameScope.SetNameScope(chatIntercomPage, nameScope);
		grid.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		hybridWebView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("webViewChat", (object)hybridWebView);
		if (hybridWebView.StyleId == null)
		{
			hybridWebView.StyleId = "webViewChat";
		}
		webViewChat = hybridWebView;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)chatIntercomPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid.Children.Add(customNavBar);
		hybridWebView.SetValue(Grid.RowProperty, 1);
		bindingExtension.Path = "SourceIntercom";
		bindingExtension.TypedBinding = new TypedBinding<ChatIntercomPageViewModel, WebViewSource>((ChatIntercomPageViewModel P_0) => (P_0 != null) ? (P_0.SourceIntercom, true) : default((WebViewSource, bool)), (ChatIntercomPageViewModel P_0, WebViewSource P_1) =>
		{
			if (P_0 != null)
			{
				P_0.SourceIntercom = P_1;
			}
		}, new Tuple<Func<ChatIntercomPageViewModel, object>, string>[1]
		{
			new Tuple<Func<ChatIntercomPageViewModel, object>, string>((ChatIntercomPageViewModel P_0) => P_0, "SourceIntercom")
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
		hybridWebView.SetValue(VisualElement.BackgroundColorProperty, Colors.White);
		grid.Children.Add(hybridWebView);
		chatIntercomPage.SetValue(ContentPage.ContentProperty, grid);
	}
}
