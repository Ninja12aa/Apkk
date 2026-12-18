using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Controls;
using Colibri.App.ViewModels.Profile.UserInfo;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Profile.UserInfo;

[XamlFilePath("Features/Profile/UserInfo/UpdateUserDataPage.xaml")]
public class UpdateUserDataPage : BasePage
{
	private UpdateUserDataViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Colibri.App.Controls.HybridWebView hwvUpdateUserData;

	public UpdateUserDataPage(UpdateUserDataViewModel vm)
	{
		InitializeComponent();
		HideNavBar();
		HideTabBar();
		_vm = vm;
		BindingContext = vm;
		hwvUpdateUserData.JavaScriptAction += WebView_JavaScriptAction;
	}

	public void LoadInitialDataAsync(string url)
	{
		_vm.Source = new UrlWebViewSource
		{
			Url = url
		};
	}

	private async void WebView_JavaScriptAction(object sender, JavaScriptActionEventArgs e)
	{
		await _vm.HandleEventResponseFromWVAsync(e.Payload);
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("hwvUpdateUserData")]
	private void InitializeComponent()
	{
		BindingExtension bindingExtension = new BindingExtension();
		Colibri.App.Controls.HybridWebView hybridWebView = new Colibri.App.Controls.HybridWebView();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		ScrollView scrollView = new ScrollView();
		Grid grid = new Grid();
		UpdateUserDataPage updateUserDataPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(updateUserDataPage = this) ?? new NameScope());
		NameScope.SetNameScope(updateUserDataPage, nameScope);
		grid.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		hybridWebView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("hwvUpdateUserData", (object)hybridWebView);
		if (hybridWebView.StyleId == null)
		{
			hybridWebView.StyleId = "hwvUpdateUserData";
		}
		hwvUpdateUserData = hybridWebView;
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star)));
		scrollView.SetValue(Grid.RowProperty, 0);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		scrollView.SetValue(VisualElement.BackgroundColorProperty, Colors.White);
		bindingExtension.Path = "Source";
		bindingExtension.TypedBinding = new TypedBinding<UpdateUserDataViewModel, WebViewSource>((UpdateUserDataViewModel P_0) => (P_0 != null) ? (P_0.Source, true) : default((WebViewSource, bool)), (UpdateUserDataViewModel P_0, WebViewSource P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Source = P_1;
			}
		}, new Tuple<Func<UpdateUserDataViewModel, object>, string>[1]
		{
			new Tuple<Func<UpdateUserDataViewModel, object>, string>((UpdateUserDataViewModel P_0) => P_0, "Source")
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
		hybridWebView.SetValue(VisualElement.HeightRequestProperty, 700.0);
		hybridWebView.SetValue(Element.AutomationIdProperty, "UpdateUserData-Page");
		verticalStackLayout.Children.Add(hybridWebView);
		scrollView.Content = verticalStackLayout;
		grid.Children.Add(scrollView);
		updateUserDataPage.SetValue(ContentPage.ContentProperty, grid);
	}
}
