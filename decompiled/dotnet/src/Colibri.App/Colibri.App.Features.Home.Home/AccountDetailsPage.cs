using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using Colibri.App.Controls;
using Colibri.App.Controls.Converters;
using Colibri.App.Controls.Image;
using Colibri.App.Controls.List;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels;
using Colibri.App.ViewModels.Home.Home;
using CommunityToolkit.Maui.Converters;
using FFImageLoading.Maui;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Home.Home;

[XamlFilePath("Features/Home/Home/AccountDetailsPage.xaml")]
public class AccountDetailsPage : BasePage
{
	private AccountDetailsPageViewModel _vmAccountDetail;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private CustomCachedImage card;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Switch SwtEnableDisabledCard;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Colibri.App.Controls.HybridWebView hwvDetailCard;

	public AccountDetailsPage(AccountDetailsPageViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		_vmAccountDetail = vm;
		BindingContext = vm;
		hwvDetailCard.BindingContext = vm;
		hwvDetailCard.JavaScriptAction += WebView_JavaScriptAction;
	}

	private async void OnCardOpStatusSwitch_Toggled(object sender, ToggledEventArgs e)
	{
		await _vmAccountDetail.OnCardOpStatusChangedAsync(e.Value);
	}

	private void WebView_JavaScriptAction(object sender, JavaScriptActionEventArgs e)
	{
		try
		{
			Dispatcher.Dispatch(async () =>
			{
				_logService.LogInformation("WebView_JavaScriptAction", "Evento recibido Detalle tarjeta: " + e.Payload);
				if (e.Payload != null)
				{
					switch (e.Payload)
					{
					case "SendOtpToUser":
					{
						EvaluateJavaScriptAsyncRequest request = new EvaluateJavaScriptAsyncRequest("ShowCardData(null);");
						await hwvDetailCard.EvaluateJavaScriptAsync(request);
						break;
					}
					case "CardDataShowed":
						ReCalculateWV(heightMax: true);
						break;
					case "FinishComponent":
						ReCalculateWV();
						break;
					}
				}
				await _vmAccountDetail.HandleEventResponseFromSCAsync(e.Payload);
			});
		}
		catch (Exception exception)
		{
			_logService.LogError("WebView_JavaScriptAction", exception);
		}
	}

	private void ReCalculateWV(bool heightMax = false)
	{
		_logService.LogInformation("ReCalculateWV", $"heightMax: {heightMax}");
		if (heightMax)
		{
			hwvDetailCard.HeightRequest = 165.0;
		}
		else
		{
			hwvDetailCard.HeightRequest = 30.0;
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("card")]
	[MemberNotNull("SwtEnableDisabledCard")]
	[MemberNotNull("hwvDetailCard")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		CommunityToolkit.Maui.Converters.EnumToBoolConverter enumToBoolConverter = new CommunityToolkit.Maui.Converters.EnumToBoolConverter();
		StringToImageSourceConverter value = new StringToImageSourceConverter();
		CollectionToBoolConverter value2 = new CollectionToBoolConverter();
		BoolToGridLengthConverter value3 = new BoolToGridLengthConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		CustomNavBar customNavBar = new CustomNavBar();
		BindingExtension bindingExtension = new BindingExtension();
		CustomCachedImage customCachedImage = new CustomCachedImage();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		Label label = new Label();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Label label2 = new Label();
		HorizontalStackLayout horizontalStackLayout = new HorizontalStackLayout();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label3 = new Label();
		StackLayout stackLayout = new StackLayout();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		RowDefinition rowDefinition = new RowDefinition();
		RowDefinition rowDefinition2 = new RowDefinition();
		RowDefinition rowDefinition3 = new RowDefinition();
		RowDefinition rowDefinition4 = new RowDefinition();
		RowDefinition rowDefinition5 = new RowDefinition();
		RowDefinition rowDefinition6 = new RowDefinition();
		RowDefinition rowDefinition7 = new RowDefinition();
		RowDefinition rowDefinition8 = new RowDefinition();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		RowDefinition rowDefinition9 = new RowDefinition();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		RowDefinition rowDefinition10 = new RowDefinition();
		RowDefinition rowDefinition11 = new RowDefinition();
		BindingExtension bindingExtension7 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label4 = new Label();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		Label label5 = new Label();
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Label label6 = new Label();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		BoxView boxView2 = new BoxView();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label7 = new Label();
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Label label8 = new Label();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		BoxView boxView3 = new BoxView();
		BindingExtension bindingExtension12 = new BindingExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Label label9 = new Label();
		StaticResourceExtension staticResourceExtension5 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject = StatusLoadedObject.IsLoadedAndAvailable;
		BindingExtension bindingExtension14 = new BindingExtension();
		BindingExtension bindingExtension15 = new BindingExtension();
		BindingExtension bindingExtension16 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Switch obj = new Switch();
		StaticResourceExtension staticResourceExtension6 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject2 = StatusLoadedObject.IsLoadedAndNotAvailable;
		BindingExtension bindingExtension17 = new BindingExtension();
		BindingExtension bindingExtension18 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		Label label10 = new Label();
		BindingExtension bindingExtension19 = new BindingExtension();
		StaticResourceExtension staticResourceExtension7 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject3 = StatusLoadedObject.Loading;
		BindingExtension bindingExtension20 = new BindingExtension();
		StaticResourceExtension staticResourceExtension8 = new StaticResourceExtension();
		BindingExtension bindingExtension21 = new BindingExtension();
		ActivityIndicator activityIndicator = new ActivityIndicator();
		Grid grid = new Grid();
		BindingExtension bindingExtension22 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		BoxView boxView4 = new BoxView();
		BindingExtension bindingExtension23 = new BindingExtension();
		BindingExtension bindingExtension24 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		Label label11 = new Label();
		BindingExtension bindingExtension25 = new BindingExtension();
		BindingExtension bindingExtension26 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Label label12 = new Label();
		BindingExtension bindingExtension27 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		BoxView boxView5 = new BoxView();
		BindingExtension bindingExtension28 = new BindingExtension();
		ActionList actionList = new ActionList();
		BindingExtension bindingExtension29 = new BindingExtension();
		BindingExtension bindingExtension30 = new BindingExtension();
		StaticResourceExtension staticResourceExtension9 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject4 = StatusLoadedObject.IsLoadedAndAvailable;
		BindingExtension bindingExtension31 = new BindingExtension();
		Colibri.App.Controls.HybridWebView hybridWebView = new Colibri.App.Controls.HybridWebView();
		StaticResourceExtension staticResourceExtension10 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject5 = StatusLoadedObject.IsLoadedAndNotAvailable;
		BindingExtension bindingExtension32 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		Label label13 = new Label();
		StaticResourceExtension staticResourceExtension11 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject6 = StatusLoadedObject.IsLoadedAndNotAvailable;
		BindingExtension bindingExtension33 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Label label14 = new Label();
		StaticResourceExtension staticResourceExtension12 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject7 = StatusLoadedObject.Loading;
		BindingExtension bindingExtension34 = new BindingExtension();
		StaticResourceExtension staticResourceExtension13 = new StaticResourceExtension();
		StatusLoadedObject statusLoadedObject8 = StatusLoadedObject.Loading;
		BindingExtension bindingExtension35 = new BindingExtension();
		ActivityIndicator activityIndicator2 = new ActivityIndicator();
		Grid grid2 = new Grid();
		Grid grid3 = new Grid();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		Grid grid4 = new Grid();
		Border border = new Border();
		Grid grid5 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid6 = new Grid();
		AccountDetailsPage accountDetailsPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(accountDetailsPage = this) ?? new NameScope());
		NameScope.SetNameScope(accountDetailsPage, nameScope);
		grid6.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid5.transientNamescope = nameScope;
		customCachedImage.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("card", (object)customCachedImage);
		if (customCachedImage.StyleId == null)
		{
			customCachedImage.StyleId = "card";
		}
		verticalStackLayout.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		horizontalStackLayout.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid4.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		boxView2.transientNamescope = nameScope;
		label7.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		boxView3.transientNamescope = nameScope;
		label9.transientNamescope = nameScope;
		obj.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("SwtEnableDisabledCard", (object)obj);
		if (obj.StyleId == null)
		{
			obj.StyleId = "SwtEnableDisabledCard";
		}
		label10.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		activityIndicator.transientNamescope = nameScope;
		boxView4.transientNamescope = nameScope;
		label11.transientNamescope = nameScope;
		label12.transientNamescope = nameScope;
		boxView5.transientNamescope = nameScope;
		actionList.transientNamescope = nameScope;
		verticalStackLayout2.transientNamescope = nameScope;
		hybridWebView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("hwvDetailCard", (object)hybridWebView);
		if (hybridWebView.StyleId == null)
		{
			hybridWebView.StyleId = "hwvDetailCard";
		}
		grid3.transientNamescope = nameScope;
		label13.transientNamescope = nameScope;
		label14.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		activityIndicator2.transientNamescope = nameScope;
		card = customCachedImage;
		SwtEnableDisabledCard = obj;
		hwvDetailCard = hybridWebView;
		accountDetailsPage.Resources = resourceDictionary;
		ICommunityToolkitValueConverter value4 = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("InvertedBoolConverter", value4);
		ICommunityToolkitValueConverter value5 = ((IMarkupExtension<ICommunityToolkitValueConverter>)enumToBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("EnumToBoolConverter", value5);
		resourceDictionary.Add("stringToImageSourceConverter", value);
		resourceDictionary.Add("CollectionToBoolConverter", value2);
		resourceDictionary.Add("BoolToGridLengthConverter", value3);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)accountDetailsPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		accountDetailsPage.Resources = resourceDictionary;
		grid6.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid6.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid5.SetValue(View.MarginProperty, new Thickness(18.0));
		grid5.SetValue(Grid.RowSpacingProperty, 25.0);
		grid5.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		customCachedImage.SetValue(Grid.RowProperty, 0);
		customCachedImage.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		customCachedImage.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		customCachedImage.SetValue(VisualElement.HeightRequestProperty, 140.0);
		bindingExtension.Path = "CurrentAccount.ImageProduct";
		bindingExtension.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).ImageProduct, true);
				}
			}
			return ((string, bool))default;
		}, (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).ImageProduct = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "ImageProduct")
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
		customCachedImage.SetBinding(CachedImage.SourceProperty, typedBinding);
		customCachedImage.SetValue(SemanticProperties.DescriptionProperty, "Tarjeta principal");
		customCachedImage.SetValue(CachedImage.ErrorPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
		customCachedImage.SetValue(CachedImage.LoadingPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
		customCachedImage.SetValue(Element.AutomationIdProperty, "ImageCard-AccountDetail");
		grid5.Children.Add(customCachedImage);
		verticalStackLayout.SetValue(Grid.RowProperty, 1);
		verticalStackLayout.SetValue(View.MarginProperty, new Thickness(0.0, -15.0, 0.0, 0.0));
		verticalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		bindingExtension2.Path = "CurrentAccount.DisplayedDetailsBalanceTitle";
		bindingExtension2.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).DisplayedDetailsBalanceTitle, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "DisplayedDetailsBalanceTitle")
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
		label.SetBinding(Label.TextProperty, typedBinding2);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension2.Key = "Default80";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(52, 28)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource2.Key);
		label.SetValue(Label.FontSizeProperty, 16.0);
		label.SetValue(Element.AutomationIdProperty, "LblBalanceTxt-AccountDetail");
		verticalStackLayout.Children.Add(label);
		horizontalStackLayout.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		bindingExtension3.Path = "CurrentAccount.DisplayedMainBalanceLabel";
		bindingExtension3.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).DisplayedMainBalanceLabel, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "DisplayedMainBalanceLabel")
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
		label2.SetBinding(Label.TextProperty, typedBinding3);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension3.Key = "Default80";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(61, 36)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label2.SetValue(Label.FontSizeProperty, 35.0);
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label2.SetValue(Element.AutomationIdProperty, "LblBalanceValue-AccountDetail");
		horizontalStackLayout.Children.Add(label2);
		stackLayout.Children.Add(horizontalStackLayout);
		bindingExtension4.Path = "CurrentAccount.DisplayedMainBalanceCurrency";
		bindingExtension4.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).DisplayedMainBalanceCurrency, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "DisplayedMainBalanceCurrency")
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
		label3.SetBinding(Label.TextProperty, typedBinding4);
		label3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(69, 32)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label3.SetValue(Label.FontSizeProperty, 16.0);
		label3.SetValue(Element.AutomationIdProperty, "LblBalanceCurrency-AccountDetail");
		stackLayout.Children.Add(label3);
		verticalStackLayout.Children.Add(stackLayout);
		grid5.Children.Add(verticalStackLayout);
		border.SetValue(Grid.RowProperty, 2);
		dynamicResourceExtension5.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(77, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource5.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		grid4.SetValue(Grid.RowSpacingProperty, 20.0);
		grid4.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 20.0, 0.0));
		grid4.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		rowDefinition.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition);
		rowDefinition2.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition2);
		rowDefinition3.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition3);
		rowDefinition4.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition4);
		rowDefinition5.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition5);
		rowDefinition6.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition6);
		rowDefinition7.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition7);
		rowDefinition8.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition8);
		staticResourceExtension.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension14 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 8];
		array[0] = bindingExtension5;
		array[1] = rowDefinition9;
		array[2] = grid4;
		array[3] = border;
		array[4] = grid5;
		array[5] = scrollView;
		array[6] = grid6;
		array[7] = accountDetailsPage;
		object service;
		xamlServiceProvider6.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider6.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider6.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(92, 44)));
		object converter = staticResourceExtension14.ProvideValue(xamlServiceProvider6);
		bindingExtension5.Converter = (IValueConverter)converter;
		bindingExtension5.Path = "WildCardIsVisible";
		bindingExtension5.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.WildCardIsVisible, true) : default((bool, bool)), (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.WildCardIsVisible = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "WildCardIsVisible")
		});
		bindingExtension5.TypedBinding.Mode = bindingExtension5.Mode;
		bindingExtension5.TypedBinding.Converter = bindingExtension5.Converter;
		bindingExtension5.TypedBinding.ConverterParameter = bindingExtension5.ConverterParameter;
		bindingExtension5.TypedBinding.StringFormat = bindingExtension5.StringFormat;
		bindingExtension5.TypedBinding.Source = bindingExtension5.Source;
		bindingExtension5.TypedBinding.UpdateSourceEventName = bindingExtension5.UpdateSourceEventName;
		bindingExtension5.TypedBinding.FallbackValue = bindingExtension5.FallbackValue;
		bindingExtension5.TypedBinding.TargetNullValue = bindingExtension5.TargetNullValue;
		BindingBase typedBinding5 = bindingExtension5.TypedBinding;
		rowDefinition9.SetBinding(RowDefinition.HeightProperty, typedBinding5);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition9);
		staticResourceExtension2.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension15 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 8];
		array2[0] = bindingExtension6;
		array2[1] = rowDefinition10;
		array2[2] = grid4;
		array2[3] = border;
		array2[4] = grid5;
		array2[5] = scrollView;
		array2[6] = grid6;
		array2[7] = accountDetailsPage;
		object service2;
		xamlServiceProvider7.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider7.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider7.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(93, 44)));
		object converter2 = staticResourceExtension15.ProvideValue(xamlServiceProvider7);
		bindingExtension6.Converter = (IValueConverter)converter2;
		bindingExtension6.Path = "WildCardIsVisible";
		bindingExtension6.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.WildCardIsVisible, true) : default((bool, bool)), (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.WildCardIsVisible = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "WildCardIsVisible")
		});
		bindingExtension6.TypedBinding.Mode = bindingExtension6.Mode;
		bindingExtension6.TypedBinding.Converter = bindingExtension6.Converter;
		bindingExtension6.TypedBinding.ConverterParameter = bindingExtension6.ConverterParameter;
		bindingExtension6.TypedBinding.StringFormat = bindingExtension6.StringFormat;
		bindingExtension6.TypedBinding.Source = bindingExtension6.Source;
		bindingExtension6.TypedBinding.UpdateSourceEventName = bindingExtension6.UpdateSourceEventName;
		bindingExtension6.TypedBinding.FallbackValue = bindingExtension6.FallbackValue;
		bindingExtension6.TypedBinding.TargetNullValue = bindingExtension6.TargetNullValue;
		BindingBase typedBinding6 = bindingExtension6.TypedBinding;
		rowDefinition10.SetBinding(RowDefinition.HeightProperty, typedBinding6);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition10);
		rowDefinition11.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition11);
		label4.SetValue(Grid.RowProperty, 0);
		label4.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension7.Path = "CurrentAccount.Alias";
		bindingExtension7.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).Alias, true);
				}
			}
			return ((string, bool))default;
		}, (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).Alias = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "Alias")
		});
		bindingExtension7.TypedBinding.Mode = bindingExtension7.Mode;
		bindingExtension7.TypedBinding.Converter = bindingExtension7.Converter;
		bindingExtension7.TypedBinding.ConverterParameter = bindingExtension7.ConverterParameter;
		bindingExtension7.TypedBinding.StringFormat = bindingExtension7.StringFormat;
		bindingExtension7.TypedBinding.Source = bindingExtension7.Source;
		bindingExtension7.TypedBinding.UpdateSourceEventName = bindingExtension7.UpdateSourceEventName;
		bindingExtension7.TypedBinding.FallbackValue = bindingExtension7.FallbackValue;
		bindingExtension7.TypedBinding.TargetNullValue = bindingExtension7.TargetNullValue;
		BindingBase typedBinding7 = bindingExtension7.TypedBinding;
		label4.SetBinding(Label.TextProperty, typedBinding7);
		label4.SetValue(Label.PaddingProperty, new Thickness(20.0, 20.0, 20.0, 0.0));
		dynamicResourceExtension6.Key = "Default80";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(101, 33)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label4.SetValue(Label.FontSizeProperty, 20.0);
		label4.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label4.SetValue(Element.AutomationIdProperty, "LblAcountDetail-AccountDetail");
		grid4.Children.Add(label4);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension7.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(108, 37)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource7.Key);
		grid4.Children.Add(boxView);
		staticResourceExtension3.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension16 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 8];
		array3[0] = bindingExtension8;
		array3[1] = label5;
		array3[2] = grid4;
		array3[3] = border;
		array3[4] = grid5;
		array3[5] = scrollView;
		array3[6] = grid6;
		array3[7] = accountDetailsPage;
		object service3;
		xamlServiceProvider10.Add(typeFromHandle3, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[9] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider10.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider10.Add(typeof(IRootObjectProvider), service3);
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(110, 32)));
		object converter3 = staticResourceExtension16.ProvideValue(xamlServiceProvider10);
		bindingExtension8.Converter = (IValueConverter)converter3;
		bindingExtension8.Path = "CurrentAccount.CardDetailVisibility";
		bindingExtension8.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).CardDetailVisibility, true);
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).CardDetailVisibility = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardDetailVisibility")
		});
		bindingExtension8.TypedBinding.Mode = bindingExtension8.Mode;
		bindingExtension8.TypedBinding.Converter = bindingExtension8.Converter;
		bindingExtension8.TypedBinding.ConverterParameter = bindingExtension8.ConverterParameter;
		bindingExtension8.TypedBinding.StringFormat = bindingExtension8.StringFormat;
		bindingExtension8.TypedBinding.Source = bindingExtension8.Source;
		bindingExtension8.TypedBinding.UpdateSourceEventName = bindingExtension8.UpdateSourceEventName;
		bindingExtension8.TypedBinding.FallbackValue = bindingExtension8.FallbackValue;
		bindingExtension8.TypedBinding.TargetNullValue = bindingExtension8.TargetNullValue;
		BindingBase typedBinding8 = bindingExtension8.TypedBinding;
		label5.SetBinding(VisualElement.IsVisibleProperty, typedBinding8);
		label5.SetValue(Grid.RowProperty, 2);
		label5.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension8.Key = "LBTNC";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(113, 33)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextProperty, dynamicResource8.Key);
		label5.SetValue(Label.PaddingProperty, new Thickness(20.0, 0.0, 0.0, 0.0));
		dynamicResourceExtension9.Key = "Default60";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(115, 33)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
		label5.SetValue(Label.FontSizeProperty, 16.0);
		label5.SetValue(Element.AutomationIdProperty, "LblCard-AccountDetail");
		grid4.Children.Add(label5);
		staticResourceExtension4.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension17 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IProvideValueTarget);
		object[] array4 = new object[0 + 8];
		array4[0] = bindingExtension9;
		array4[1] = label6;
		array4[2] = grid4;
		array4[3] = border;
		array4[4] = grid5;
		array4[5] = scrollView;
		array4[6] = grid6;
		array4[7] = accountDetailsPage;
		object service4;
		xamlServiceProvider13.Add(typeFromHandle4, service4 = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[9] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider13.Add(typeof(IReferenceProvider), service4);
		xamlServiceProvider13.Add(typeof(IRootObjectProvider), service4);
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(119, 32)));
		object converter4 = staticResourceExtension17.ProvideValue(xamlServiceProvider13);
		bindingExtension9.Converter = (IValueConverter)converter4;
		bindingExtension9.Path = "CurrentAccount.CardDetailVisibility";
		bindingExtension9.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).CardDetailVisibility, true);
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).CardDetailVisibility = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardDetailVisibility")
		});
		bindingExtension9.TypedBinding.Mode = bindingExtension9.Mode;
		bindingExtension9.TypedBinding.Converter = bindingExtension9.Converter;
		bindingExtension9.TypedBinding.ConverterParameter = bindingExtension9.ConverterParameter;
		bindingExtension9.TypedBinding.StringFormat = bindingExtension9.StringFormat;
		bindingExtension9.TypedBinding.Source = bindingExtension9.Source;
		bindingExtension9.TypedBinding.UpdateSourceEventName = bindingExtension9.UpdateSourceEventName;
		bindingExtension9.TypedBinding.FallbackValue = bindingExtension9.FallbackValue;
		bindingExtension9.TypedBinding.TargetNullValue = bindingExtension9.TargetNullValue;
		BindingBase typedBinding9 = bindingExtension9.TypedBinding;
		label6.SetBinding(VisualElement.IsVisibleProperty, typedBinding9);
		label6.SetValue(Grid.RowProperty, 2);
		label6.SetValue(Grid.ColumnProperty, 1);
		bindingExtension10.Path = "CurrentAccount.Masked";
		bindingExtension10.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).Masked, true);
				}
			}
			return ((string, bool))default;
		}, (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).Masked = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "Masked")
		});
		bindingExtension10.TypedBinding.Mode = bindingExtension10.Mode;
		bindingExtension10.TypedBinding.Converter = bindingExtension10.Converter;
		bindingExtension10.TypedBinding.ConverterParameter = bindingExtension10.ConverterParameter;
		bindingExtension10.TypedBinding.StringFormat = bindingExtension10.StringFormat;
		bindingExtension10.TypedBinding.Source = bindingExtension10.Source;
		bindingExtension10.TypedBinding.UpdateSourceEventName = bindingExtension10.UpdateSourceEventName;
		bindingExtension10.TypedBinding.FallbackValue = bindingExtension10.FallbackValue;
		bindingExtension10.TypedBinding.TargetNullValue = bindingExtension10.TargetNullValue;
		BindingBase typedBinding10 = bindingExtension10.TypedBinding;
		label6.SetBinding(Label.TextProperty, typedBinding10);
		label6.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label6.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label6.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension10.Key = "Default60";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(126, 33)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource10.Key);
		label6.SetValue(Label.FontSizeProperty, 16.0);
		label6.SetValue(Element.AutomationIdProperty, "LblCardValue-AccountDetail");
		grid4.Children.Add(label6);
		boxView2.SetValue(Grid.RowProperty, 3);
		boxView2.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension11.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(132, 37)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)boxView2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource11.Key);
		grid4.Children.Add(boxView2);
		label7.SetValue(Grid.RowProperty, 4);
		label7.SetValue(Grid.ColumnProperty, 0);
		label7.SetValue(Label.TextProperty, "Número de cuenta");
		label7.SetValue(Label.PaddingProperty, new Thickness(20.0, 0.0, 0.0, 0.0));
		dynamicResourceExtension12.Key = "Default60";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(138, 33)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label7.SetValue(Label.FontSizeProperty, 16.0);
		label7.SetValue(Element.AutomationIdProperty, "LblAccount-AccountDetail");
		grid4.Children.Add(label7);
		label8.SetValue(Grid.RowProperty, 4);
		label8.SetValue(Grid.ColumnProperty, 1);
		bindingExtension11.Path = "CurrentAccount.AccountNumber";
		bindingExtension11.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).AccountNumber, true);
				}
			}
			return ((string, bool))default;
		}, (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).AccountNumber = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "AccountNumber")
		});
		bindingExtension11.TypedBinding.Mode = bindingExtension11.Mode;
		bindingExtension11.TypedBinding.Converter = bindingExtension11.Converter;
		bindingExtension11.TypedBinding.ConverterParameter = bindingExtension11.ConverterParameter;
		bindingExtension11.TypedBinding.StringFormat = bindingExtension11.StringFormat;
		bindingExtension11.TypedBinding.Source = bindingExtension11.Source;
		bindingExtension11.TypedBinding.UpdateSourceEventName = bindingExtension11.UpdateSourceEventName;
		bindingExtension11.TypedBinding.FallbackValue = bindingExtension11.FallbackValue;
		bindingExtension11.TypedBinding.TargetNullValue = bindingExtension11.TargetNullValue;
		BindingBase typedBinding11 = bindingExtension11.TypedBinding;
		label8.SetBinding(Label.TextProperty, typedBinding11);
		label8.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label8.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label8.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension13.Key = "Default60";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(148, 33)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
		label8.SetValue(Label.FontSizeProperty, 16.0);
		label8.SetValue(Element.AutomationIdProperty, "LblAccountValue-AccountDetail");
		grid4.Children.Add(label8);
		boxView3.SetValue(Grid.RowProperty, 5);
		boxView3.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension14.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(154, 37)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)boxView3).SetDynamicResource(VisualElement.StyleProperty, dynamicResource14.Key);
		grid4.Children.Add(boxView3);
		label9.SetValue(Grid.RowProperty, 6);
		label9.SetValue(Grid.ColumnProperty, 0);
		bindingExtension12.Path = "CurrentAccount.CardOpStatus.CardStatusVisibility";
		bindingExtension12.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).CardStatusVisibility, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).CardStatusVisibility = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "CardStatusVisibility")
		});
		bindingExtension12.TypedBinding.Mode = bindingExtension12.Mode;
		bindingExtension12.TypedBinding.Converter = bindingExtension12.Converter;
		bindingExtension12.TypedBinding.ConverterParameter = bindingExtension12.ConverterParameter;
		bindingExtension12.TypedBinding.StringFormat = bindingExtension12.StringFormat;
		bindingExtension12.TypedBinding.Source = bindingExtension12.Source;
		bindingExtension12.TypedBinding.UpdateSourceEventName = bindingExtension12.UpdateSourceEventName;
		bindingExtension12.TypedBinding.FallbackValue = bindingExtension12.FallbackValue;
		bindingExtension12.TypedBinding.TargetNullValue = bindingExtension12.TargetNullValue;
		BindingBase typedBinding12 = bindingExtension12.TypedBinding;
		label9.SetBinding(VisualElement.IsVisibleProperty, typedBinding12);
		bindingExtension13.Path = "CurrentAccount.CardOpStatus.CardStatusDescriptionAction";
		bindingExtension13.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).CardStatusDescriptionAction, true);
					}
				}
			}
			return ((string, bool))default;
		}, (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).CardStatusDescriptionAction = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "CardStatusDescriptionAction")
		});
		bindingExtension13.TypedBinding.Mode = bindingExtension13.Mode;
		bindingExtension13.TypedBinding.Converter = bindingExtension13.Converter;
		bindingExtension13.TypedBinding.ConverterParameter = bindingExtension13.ConverterParameter;
		bindingExtension13.TypedBinding.StringFormat = bindingExtension13.StringFormat;
		bindingExtension13.TypedBinding.Source = bindingExtension13.Source;
		bindingExtension13.TypedBinding.UpdateSourceEventName = bindingExtension13.UpdateSourceEventName;
		bindingExtension13.TypedBinding.FallbackValue = bindingExtension13.FallbackValue;
		bindingExtension13.TypedBinding.TargetNullValue = bindingExtension13.TargetNullValue;
		BindingBase typedBinding13 = bindingExtension13.TypedBinding;
		label9.SetBinding(Label.TextProperty, typedBinding13);
		label9.SetValue(Label.PaddingProperty, new Thickness(20.0, 0.0, 0.0, 0.0));
		dynamicResourceExtension15.Key = "Default60";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(161, 33)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource15.Key);
		label9.SetValue(Label.FontSizeProperty, 16.0);
		label9.SetValue(Element.AutomationIdProperty, "LblOnOffCard-AccountDetail");
		grid4.Children.Add(label9);
		obj.SetValue(Grid.RowProperty, 6);
		obj.SetValue(Grid.ColumnProperty, 1);
		staticResourceExtension5.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension18 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		Type? typeFromHandle5 = typeof(IProvideValueTarget);
		object[] array5 = new object[0 + 8];
		array5[0] = bindingExtension14;
		array5[1] = obj;
		array5[2] = grid4;
		array5[3] = border;
		array5[4] = grid5;
		array5[5] = scrollView;
		array5[6] = grid6;
		array5[7] = accountDetailsPage;
		object service5;
		xamlServiceProvider20.Add(typeFromHandle5, service5 = new SimpleValueTargetProvider(array5, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[9] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider20.Add(typeof(IReferenceProvider), service5);
		xamlServiceProvider20.Add(typeof(IRootObjectProvider), service5);
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(168, 33)));
		object converter5 = staticResourceExtension18.ProvideValue(xamlServiceProvider20);
		bindingExtension14.Converter = (IValueConverter)converter5;
		bindingExtension14.ConverterParameter = statusLoadedObject;
		bindingExtension14.Path = "CurrentAccount.CardOpStatus.StatusLoadedObject";
		bindingExtension14.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).StatusLoadedObject, true);
					}
				}
			}
			return ((StatusLoadedObject, bool))default;
		}, (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).StatusLoadedObject = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "StatusLoadedObject")
		});
		bindingExtension14.TypedBinding.Mode = bindingExtension14.Mode;
		bindingExtension14.TypedBinding.Converter = bindingExtension14.Converter;
		bindingExtension14.TypedBinding.ConverterParameter = bindingExtension14.ConverterParameter;
		bindingExtension14.TypedBinding.StringFormat = bindingExtension14.StringFormat;
		bindingExtension14.TypedBinding.Source = bindingExtension14.Source;
		bindingExtension14.TypedBinding.UpdateSourceEventName = bindingExtension14.UpdateSourceEventName;
		bindingExtension14.TypedBinding.FallbackValue = bindingExtension14.FallbackValue;
		bindingExtension14.TypedBinding.TargetNullValue = bindingExtension14.TargetNullValue;
		BindingBase typedBinding14 = bindingExtension14.TypedBinding;
		obj.SetBinding(VisualElement.IsVisibleProperty, typedBinding14);
		bindingExtension15.Path = "CurrentAccount.CardOpStatus.CanChangeCardStatus";
		bindingExtension15.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).CanChangeCardStatus, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).CanChangeCardStatus = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "CanChangeCardStatus")
		});
		bindingExtension15.TypedBinding.Mode = bindingExtension15.Mode;
		bindingExtension15.TypedBinding.Converter = bindingExtension15.Converter;
		bindingExtension15.TypedBinding.ConverterParameter = bindingExtension15.ConverterParameter;
		bindingExtension15.TypedBinding.StringFormat = bindingExtension15.StringFormat;
		bindingExtension15.TypedBinding.Source = bindingExtension15.Source;
		bindingExtension15.TypedBinding.UpdateSourceEventName = bindingExtension15.UpdateSourceEventName;
		bindingExtension15.TypedBinding.FallbackValue = bindingExtension15.FallbackValue;
		bindingExtension15.TypedBinding.TargetNullValue = bindingExtension15.TargetNullValue;
		BindingBase typedBinding15 = bindingExtension15.TypedBinding;
		obj.SetBinding(VisualElement.IsEnabledProperty, typedBinding15);
		bindingExtension16.Path = "CardOpStatusIsToggled";
		bindingExtension16.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.CardOpStatusIsToggled, true) : default((bool, bool)), (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.CardOpStatusIsToggled = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CardOpStatusIsToggled")
		});
		bindingExtension16.TypedBinding.Mode = bindingExtension16.Mode;
		bindingExtension16.TypedBinding.Converter = bindingExtension16.Converter;
		bindingExtension16.TypedBinding.ConverterParameter = bindingExtension16.ConverterParameter;
		bindingExtension16.TypedBinding.StringFormat = bindingExtension16.StringFormat;
		bindingExtension16.TypedBinding.Source = bindingExtension16.Source;
		bindingExtension16.TypedBinding.UpdateSourceEventName = bindingExtension16.UpdateSourceEventName;
		bindingExtension16.TypedBinding.FallbackValue = bindingExtension16.FallbackValue;
		bindingExtension16.TypedBinding.TargetNullValue = bindingExtension16.TargetNullValue;
		BindingBase typedBinding16 = bindingExtension16.TypedBinding;
		obj.SetBinding(Switch.IsToggledProperty, typedBinding16);
		obj.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		obj.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		obj.SetValue(View.MarginProperty, new Thickness(0.0, -15.0, 0.0, -15.0));
		dynamicResourceExtension16.Key = "SwitchPrimaryStyle";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(174, 33)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)obj).SetDynamicResource(VisualElement.StyleProperty, dynamicResource16.Key);
		obj.SetValue(Element.AutomationIdProperty, "SwtOnOffCard-AccountDetail");
		grid4.Children.Add(obj);
		label10.SetValue(Grid.RowProperty, 6);
		label10.SetValue(Grid.ColumnProperty, 1);
		staticResourceExtension6.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension19 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		Type? typeFromHandle6 = typeof(IProvideValueTarget);
		object[] array6 = new object[0 + 8];
		array6[0] = bindingExtension17;
		array6[1] = label10;
		array6[2] = grid4;
		array6[3] = border;
		array6[4] = grid5;
		array6[5] = scrollView;
		array6[6] = grid6;
		array6[7] = accountDetailsPage;
		object service6;
		xamlServiceProvider22.Add(typeFromHandle6, service6 = new SimpleValueTargetProvider(array6, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[9] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider22.Add(typeof(IReferenceProvider), service6);
		xamlServiceProvider22.Add(typeof(IRootObjectProvider), service6);
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(179, 33)));
		object converter6 = staticResourceExtension19.ProvideValue(xamlServiceProvider22);
		bindingExtension17.Converter = (IValueConverter)converter6;
		bindingExtension17.ConverterParameter = statusLoadedObject2;
		bindingExtension17.Path = "CurrentAccount.CardOpStatus.StatusLoadedObject";
		bindingExtension17.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).StatusLoadedObject, true);
					}
				}
			}
			return ((StatusLoadedObject, bool))default;
		}, (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).StatusLoadedObject = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "StatusLoadedObject")
		});
		bindingExtension17.TypedBinding.Mode = bindingExtension17.Mode;
		bindingExtension17.TypedBinding.Converter = bindingExtension17.Converter;
		bindingExtension17.TypedBinding.ConverterParameter = bindingExtension17.ConverterParameter;
		bindingExtension17.TypedBinding.StringFormat = bindingExtension17.StringFormat;
		bindingExtension17.TypedBinding.Source = bindingExtension17.Source;
		bindingExtension17.TypedBinding.UpdateSourceEventName = bindingExtension17.UpdateSourceEventName;
		bindingExtension17.TypedBinding.FallbackValue = bindingExtension17.FallbackValue;
		bindingExtension17.TypedBinding.TargetNullValue = bindingExtension17.TargetNullValue;
		BindingBase typedBinding17 = bindingExtension17.TypedBinding;
		label10.SetBinding(VisualElement.IsVisibleProperty, typedBinding17);
		bindingExtension18.Path = "CurrentAccount.CardOpStatus.IsNotAvailable.Description";
		bindingExtension18.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						obj2 = ((CardOpStatus)obj2).IsNotAvailable;
						if (obj2 != null)
						{
							return (((NotAvailable)obj2).Description, true);
						}
					}
				}
			}
			return ((string, bool))default;
		}, (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						obj2 = ((CardOpStatus)obj2).IsNotAvailable;
						if (obj2 != null)
						{
							((NotAvailable)obj2).Description = P_1;
						}
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[4]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "IsNotAvailable"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus.IsNotAvailable, "Description")
		});
		bindingExtension18.TypedBinding.Mode = bindingExtension18.Mode;
		bindingExtension18.TypedBinding.Converter = bindingExtension18.Converter;
		bindingExtension18.TypedBinding.ConverterParameter = bindingExtension18.ConverterParameter;
		bindingExtension18.TypedBinding.StringFormat = bindingExtension18.StringFormat;
		bindingExtension18.TypedBinding.Source = bindingExtension18.Source;
		bindingExtension18.TypedBinding.UpdateSourceEventName = bindingExtension18.UpdateSourceEventName;
		bindingExtension18.TypedBinding.FallbackValue = bindingExtension18.FallbackValue;
		bindingExtension18.TypedBinding.TargetNullValue = bindingExtension18.TargetNullValue;
		BindingBase typedBinding18 = bindingExtension18.TypedBinding;
		label10.SetBinding(Label.TextProperty, typedBinding18);
		label10.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		label10.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label10.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label10.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension17.Key = "Default60";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(185, 33)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource17.Key);
		label10.SetValue(Label.FontSizeProperty, 16.0);
		label10.SetValue(Element.AutomationIdProperty, "LblAccountValue-AccountDetail");
		grid4.Children.Add(label10);
		grid.SetValue(Grid.RowProperty, 6);
		grid.SetValue(Grid.ColumnProperty, 1);
		bindingExtension19.Path = "CurrentAccount.CardOpStatus.CardStatusVisibility";
		bindingExtension19.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).CardStatusVisibility, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).CardStatusVisibility = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "CardStatusVisibility")
		});
		bindingExtension19.TypedBinding.Mode = bindingExtension19.Mode;
		bindingExtension19.TypedBinding.Converter = bindingExtension19.Converter;
		bindingExtension19.TypedBinding.ConverterParameter = bindingExtension19.ConverterParameter;
		bindingExtension19.TypedBinding.StringFormat = bindingExtension19.StringFormat;
		bindingExtension19.TypedBinding.Source = bindingExtension19.Source;
		bindingExtension19.TypedBinding.UpdateSourceEventName = bindingExtension19.UpdateSourceEventName;
		bindingExtension19.TypedBinding.FallbackValue = bindingExtension19.FallbackValue;
		bindingExtension19.TypedBinding.TargetNullValue = bindingExtension19.TargetNullValue;
		BindingBase typedBinding19 = bindingExtension19.TypedBinding;
		grid.SetBinding(VisualElement.IsVisibleProperty, typedBinding19);
		grid.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		grid.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		grid.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		staticResourceExtension7.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension20 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		Type? typeFromHandle7 = typeof(IProvideValueTarget);
		object[] array7 = new object[0 + 9];
		array7[0] = bindingExtension20;
		array7[1] = activityIndicator;
		array7[2] = grid;
		array7[3] = grid4;
		array7[4] = border;
		array7[5] = grid5;
		array7[6] = scrollView;
		array7[7] = grid6;
		array7[8] = accountDetailsPage;
		object service7;
		xamlServiceProvider24.Add(typeFromHandle7, service7 = new SimpleValueTargetProvider(array7, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider24.Add(typeof(IReferenceProvider), service7);
		xamlServiceProvider24.Add(typeof(IRootObjectProvider), service7);
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(197, 48)));
		object converter7 = staticResourceExtension20.ProvideValue(xamlServiceProvider24);
		bindingExtension20.Converter = (IValueConverter)converter7;
		bindingExtension20.ConverterParameter = statusLoadedObject3;
		bindingExtension20.Path = "CurrentAccount.CardOpStatus.StatusLoadedObject";
		bindingExtension20.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).StatusLoadedObject, true);
					}
				}
			}
			return ((StatusLoadedObject, bool))default;
		}, (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).StatusLoadedObject = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "StatusLoadedObject")
		});
		bindingExtension20.TypedBinding.Mode = bindingExtension20.Mode;
		bindingExtension20.TypedBinding.Converter = bindingExtension20.Converter;
		bindingExtension20.TypedBinding.ConverterParameter = bindingExtension20.ConverterParameter;
		bindingExtension20.TypedBinding.StringFormat = bindingExtension20.StringFormat;
		bindingExtension20.TypedBinding.Source = bindingExtension20.Source;
		bindingExtension20.TypedBinding.UpdateSourceEventName = bindingExtension20.UpdateSourceEventName;
		bindingExtension20.TypedBinding.FallbackValue = bindingExtension20.FallbackValue;
		bindingExtension20.TypedBinding.TargetNullValue = bindingExtension20.TargetNullValue;
		BindingBase typedBinding20 = bindingExtension20.TypedBinding;
		activityIndicator.SetBinding(VisualElement.IsVisibleProperty, typedBinding20);
		staticResourceExtension8.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension21 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		Type? typeFromHandle8 = typeof(IProvideValueTarget);
		object[] array8 = new object[0 + 9];
		array8[0] = bindingExtension21;
		array8[1] = activityIndicator;
		array8[2] = grid;
		array8[3] = grid4;
		array8[4] = border;
		array8[5] = grid5;
		array8[6] = scrollView;
		array8[7] = grid6;
		array8[8] = accountDetailsPage;
		object service8;
		xamlServiceProvider25.Add(typeFromHandle8, service8 = new SimpleValueTargetProvider(array8, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider25.Add(typeof(IReferenceProvider), service8);
		xamlServiceProvider25.Add(typeof(IRootObjectProvider), service8);
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(198, 49)));
		object converter8 = staticResourceExtension21.ProvideValue(xamlServiceProvider25);
		bindingExtension21.Converter = (IValueConverter)converter8;
		bindingExtension21.Path = "CurrentAccount.CardOpStatus.IsLoaded";
		bindingExtension21.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).IsLoaded, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).IsLoaded = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "IsLoaded")
		});
		bindingExtension21.TypedBinding.Mode = bindingExtension21.Mode;
		bindingExtension21.TypedBinding.Converter = bindingExtension21.Converter;
		bindingExtension21.TypedBinding.ConverterParameter = bindingExtension21.ConverterParameter;
		bindingExtension21.TypedBinding.StringFormat = bindingExtension21.StringFormat;
		bindingExtension21.TypedBinding.Source = bindingExtension21.Source;
		bindingExtension21.TypedBinding.UpdateSourceEventName = bindingExtension21.UpdateSourceEventName;
		bindingExtension21.TypedBinding.FallbackValue = bindingExtension21.FallbackValue;
		bindingExtension21.TypedBinding.TargetNullValue = bindingExtension21.TargetNullValue;
		BindingBase typedBinding21 = bindingExtension21.TypedBinding;
		activityIndicator.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding21);
		grid.Children.Add(activityIndicator);
		grid4.Children.Add(grid);
		boxView4.SetValue(Grid.RowProperty, 7);
		boxView4.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension22.Path = "CurrentAccount.CardOpStatus.CardStatusVisibility";
		bindingExtension22.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						return (((CardOpStatus)obj2).CardStatusVisibility, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					obj2 = ((Account)obj2).CardOpStatus;
					if (obj2 != null)
					{
						((CardOpStatus)obj2).CardStatusVisibility = P_1;
					}
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[3]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardOpStatus"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount.CardOpStatus, "CardStatusVisibility")
		});
		bindingExtension22.TypedBinding.Mode = bindingExtension22.Mode;
		bindingExtension22.TypedBinding.Converter = bindingExtension22.Converter;
		bindingExtension22.TypedBinding.ConverterParameter = bindingExtension22.ConverterParameter;
		bindingExtension22.TypedBinding.StringFormat = bindingExtension22.StringFormat;
		bindingExtension22.TypedBinding.Source = bindingExtension22.Source;
		bindingExtension22.TypedBinding.UpdateSourceEventName = bindingExtension22.UpdateSourceEventName;
		bindingExtension22.TypedBinding.FallbackValue = bindingExtension22.FallbackValue;
		bindingExtension22.TypedBinding.TargetNullValue = bindingExtension22.TargetNullValue;
		BindingBase typedBinding22 = bindingExtension22.TypedBinding;
		boxView4.SetBinding(VisualElement.IsVisibleProperty, typedBinding22);
		dynamicResourceExtension18.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(204, 29)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)boxView4).SetDynamicResource(VisualElement.StyleProperty, dynamicResource18.Key);
		grid4.Children.Add(boxView4);
		label11.SetValue(Grid.RowProperty, 8);
		label11.SetValue(Grid.ColumnProperty, 0);
		bindingExtension23.Path = "WildCardIsVisible";
		bindingExtension23.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.WildCardIsVisible, true) : default((bool, bool)), (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.WildCardIsVisible = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "WildCardIsVisible")
		});
		bindingExtension23.TypedBinding.Mode = bindingExtension23.Mode;
		bindingExtension23.TypedBinding.Converter = bindingExtension23.Converter;
		bindingExtension23.TypedBinding.ConverterParameter = bindingExtension23.ConverterParameter;
		bindingExtension23.TypedBinding.StringFormat = bindingExtension23.StringFormat;
		bindingExtension23.TypedBinding.Source = bindingExtension23.Source;
		bindingExtension23.TypedBinding.UpdateSourceEventName = bindingExtension23.UpdateSourceEventName;
		bindingExtension23.TypedBinding.FallbackValue = bindingExtension23.FallbackValue;
		bindingExtension23.TypedBinding.TargetNullValue = bindingExtension23.TargetNullValue;
		BindingBase typedBinding23 = bindingExtension23.TypedBinding;
		label11.SetBinding(VisualElement.IsVisibleProperty, typedBinding23);
		bindingExtension24.Path = "WildCardTitle";
		bindingExtension24.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.WildCardTitle, true) : default((string, bool)), (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.WildCardTitle = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "WildCardTitle")
		});
		bindingExtension24.TypedBinding.Mode = bindingExtension24.Mode;
		bindingExtension24.TypedBinding.Converter = bindingExtension24.Converter;
		bindingExtension24.TypedBinding.ConverterParameter = bindingExtension24.ConverterParameter;
		bindingExtension24.TypedBinding.StringFormat = bindingExtension24.StringFormat;
		bindingExtension24.TypedBinding.Source = bindingExtension24.Source;
		bindingExtension24.TypedBinding.UpdateSourceEventName = bindingExtension24.UpdateSourceEventName;
		bindingExtension24.TypedBinding.FallbackValue = bindingExtension24.FallbackValue;
		bindingExtension24.TypedBinding.TargetNullValue = bindingExtension24.TargetNullValue;
		BindingBase typedBinding24 = bindingExtension24.TypedBinding;
		label11.SetBinding(Label.TextProperty, typedBinding24);
		label11.SetValue(Label.PaddingProperty, new Thickness(20.0, 0.0, 0.0, 0.0));
		dynamicResourceExtension19.Key = "Default60";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(211, 33)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextColorProperty, dynamicResource19.Key);
		label11.SetValue(Label.FontSizeProperty, 16.0);
		label11.SetValue(Element.AutomationIdProperty, "LblAccount-AccountDetail");
		grid4.Children.Add(label11);
		label12.SetValue(Grid.RowProperty, 8);
		label12.SetValue(Grid.ColumnProperty, 1);
		bindingExtension25.Path = "WildCardIsVisible";
		bindingExtension25.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.WildCardIsVisible, true) : default((bool, bool)), (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.WildCardIsVisible = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "WildCardIsVisible")
		});
		bindingExtension25.TypedBinding.Mode = bindingExtension25.Mode;
		bindingExtension25.TypedBinding.Converter = bindingExtension25.Converter;
		bindingExtension25.TypedBinding.ConverterParameter = bindingExtension25.ConverterParameter;
		bindingExtension25.TypedBinding.StringFormat = bindingExtension25.StringFormat;
		bindingExtension25.TypedBinding.Source = bindingExtension25.Source;
		bindingExtension25.TypedBinding.UpdateSourceEventName = bindingExtension25.UpdateSourceEventName;
		bindingExtension25.TypedBinding.FallbackValue = bindingExtension25.FallbackValue;
		bindingExtension25.TypedBinding.TargetNullValue = bindingExtension25.TargetNullValue;
		BindingBase typedBinding25 = bindingExtension25.TypedBinding;
		label12.SetBinding(VisualElement.IsVisibleProperty, typedBinding25);
		bindingExtension26.Path = "CurrentAccount.WildCard";
		bindingExtension26.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).WildCard, true);
				}
			}
			return ((string, bool))default;
		}, (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).WildCard = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "WildCard")
		});
		bindingExtension26.TypedBinding.Mode = bindingExtension26.Mode;
		bindingExtension26.TypedBinding.Converter = bindingExtension26.Converter;
		bindingExtension26.TypedBinding.ConverterParameter = bindingExtension26.ConverterParameter;
		bindingExtension26.TypedBinding.StringFormat = bindingExtension26.StringFormat;
		bindingExtension26.TypedBinding.Source = bindingExtension26.Source;
		bindingExtension26.TypedBinding.UpdateSourceEventName = bindingExtension26.UpdateSourceEventName;
		bindingExtension26.TypedBinding.FallbackValue = bindingExtension26.FallbackValue;
		bindingExtension26.TypedBinding.TargetNullValue = bindingExtension26.TargetNullValue;
		BindingBase typedBinding26 = bindingExtension26.TypedBinding;
		label12.SetBinding(Label.TextProperty, typedBinding26);
		label12.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label12.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label12.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension20.Key = "Default60";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(222, 33)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider28);
		((IDynamicResourceHandler)label12).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
		label12.SetValue(Label.FontSizeProperty, 16.0);
		label12.SetValue(Element.AutomationIdProperty, "LblAccountValue-AccountDetail");
		grid4.Children.Add(label12);
		boxView5.SetValue(Grid.RowProperty, 9);
		boxView5.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension27.Path = "WildCardIsVisible";
		bindingExtension27.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.WildCardIsVisible, true) : default((bool, bool)), (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.WildCardIsVisible = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "WildCardIsVisible")
		});
		bindingExtension27.TypedBinding.Mode = bindingExtension27.Mode;
		bindingExtension27.TypedBinding.Converter = bindingExtension27.Converter;
		bindingExtension27.TypedBinding.ConverterParameter = bindingExtension27.ConverterParameter;
		bindingExtension27.TypedBinding.StringFormat = bindingExtension27.StringFormat;
		bindingExtension27.TypedBinding.Source = bindingExtension27.Source;
		bindingExtension27.TypedBinding.UpdateSourceEventName = bindingExtension27.UpdateSourceEventName;
		bindingExtension27.TypedBinding.FallbackValue = bindingExtension27.FallbackValue;
		bindingExtension27.TypedBinding.TargetNullValue = bindingExtension27.TargetNullValue;
		BindingBase typedBinding27 = bindingExtension27.TypedBinding;
		boxView5.SetBinding(VisualElement.IsVisibleProperty, typedBinding27);
		dynamicResourceExtension21.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(229, 37)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider29);
		((IDynamicResourceHandler)boxView5).SetDynamicResource(VisualElement.StyleProperty, dynamicResource21.Key);
		grid4.Children.Add(boxView5);
		actionList.SetValue(Grid.RowProperty, 10);
		actionList.SetValue(Grid.ColumnSpanProperty, 2);
		actionList.SetValue(View.MarginProperty, new Thickness(20.0, 0.0, 0.0, 20.0));
		bindingExtension28.Path = "ItemSource";
		bindingExtension28.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, IEnumerable<ActionItem>>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.ItemSource, true) : default((IEnumerable<ActionItem>, bool)), (AccountDetailsPageViewModel P_0, IEnumerable<ActionItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ItemSource = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "ItemSource")
		});
		bindingExtension28.TypedBinding.Mode = bindingExtension28.Mode;
		bindingExtension28.TypedBinding.Converter = bindingExtension28.Converter;
		bindingExtension28.TypedBinding.ConverterParameter = bindingExtension28.ConverterParameter;
		bindingExtension28.TypedBinding.StringFormat = bindingExtension28.StringFormat;
		bindingExtension28.TypedBinding.Source = bindingExtension28.Source;
		bindingExtension28.TypedBinding.UpdateSourceEventName = bindingExtension28.UpdateSourceEventName;
		bindingExtension28.TypedBinding.FallbackValue = bindingExtension28.FallbackValue;
		bindingExtension28.TypedBinding.TargetNullValue = bindingExtension28.TargetNullValue;
		BindingBase typedBinding28 = bindingExtension28.TypedBinding;
		actionList.SetBinding(ActionList.ItemSourceProperty, typedBinding28);
		grid4.Children.Add(actionList);
		verticalStackLayout2.SetValue(Grid.RowProperty, 2);
		bindingExtension29.Path = "CurrentAccount.CardDetailVisibility";
		bindingExtension29.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, bool>((AccountDetailsPageViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					return (((Account)obj2).CardDetailVisibility, true);
				}
			}
			return ((bool, bool))default;
		}, (AccountDetailsPageViewModel P_0, bool P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((BaseViewModel)obj2).CurrentAccount;
				if (obj2 != null)
				{
					((Account)obj2).CardDetailVisibility = P_1;
				}
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[2]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0.CurrentAccount, "CardDetailVisibility")
		});
		bindingExtension29.TypedBinding.Mode = bindingExtension29.Mode;
		bindingExtension29.TypedBinding.Converter = bindingExtension29.Converter;
		bindingExtension29.TypedBinding.ConverterParameter = bindingExtension29.ConverterParameter;
		bindingExtension29.TypedBinding.StringFormat = bindingExtension29.StringFormat;
		bindingExtension29.TypedBinding.Source = bindingExtension29.Source;
		bindingExtension29.TypedBinding.UpdateSourceEventName = bindingExtension29.UpdateSourceEventName;
		bindingExtension29.TypedBinding.FallbackValue = bindingExtension29.FallbackValue;
		bindingExtension29.TypedBinding.TargetNullValue = bindingExtension29.TargetNullValue;
		BindingBase typedBinding29 = bindingExtension29.TypedBinding;
		verticalStackLayout2.SetBinding(VisualElement.IsVisibleProperty, typedBinding29);
		verticalStackLayout2.SetValue(View.MarginProperty, new Thickness(20.0, 0.0, 0.0, 0.0));
		verticalStackLayout2.SetValue(Grid.ColumnSpanProperty, 2);
		verticalStackLayout2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		verticalStackLayout2.SetValue(Element.AutomationIdProperty, "DetailCard");
		hybridWebView.SetValue(View.MarginProperty, new Thickness(0.0));
		hybridWebView.SetValue(VisualElement.HeightRequestProperty, 30.0);
		bindingExtension30.Path = "ComponentUrl";
		bindingExtension30.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, string>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.ComponentUrl, true) : default((string, bool)), (AccountDetailsPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ComponentUrl = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "ComponentUrl")
		});
		bindingExtension30.TypedBinding.Mode = bindingExtension30.Mode;
		bindingExtension30.TypedBinding.Converter = bindingExtension30.Converter;
		bindingExtension30.TypedBinding.ConverterParameter = bindingExtension30.ConverterParameter;
		bindingExtension30.TypedBinding.StringFormat = bindingExtension30.StringFormat;
		bindingExtension30.TypedBinding.Source = bindingExtension30.Source;
		bindingExtension30.TypedBinding.UpdateSourceEventName = bindingExtension30.UpdateSourceEventName;
		bindingExtension30.TypedBinding.FallbackValue = bindingExtension30.FallbackValue;
		bindingExtension30.TypedBinding.TargetNullValue = bindingExtension30.TargetNullValue;
		BindingBase typedBinding30 = bindingExtension30.TypedBinding;
		hybridWebView.SetBinding(Colibri.App.Controls.HybridWebView.SourceProperty, typedBinding30);
		staticResourceExtension9.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension22 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		Type? typeFromHandle9 = typeof(IProvideValueTarget);
		object[] array9 = new object[0 + 9];
		array9[0] = bindingExtension31;
		array9[1] = hybridWebView;
		array9[2] = verticalStackLayout2;
		array9[3] = grid4;
		array9[4] = border;
		array9[5] = grid5;
		array9[6] = scrollView;
		array9[7] = grid6;
		array9[8] = accountDetailsPage;
		object service9;
		xamlServiceProvider30.Add(typeFromHandle9, service9 = new SimpleValueTargetProvider(array9, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, accountDetailsPage));
		xamlServiceProvider30.Add(typeof(IReferenceProvider), service9);
		xamlServiceProvider30.Add(typeof(IRootObjectProvider), service9);
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(247, 53)));
		object converter9 = staticResourceExtension22.ProvideValue(xamlServiceProvider30);
		bindingExtension31.Converter = (IValueConverter)converter9;
		bindingExtension31.ConverterParameter = statusLoadedObject4;
		bindingExtension31.Path = "IsAvailableCvv";
		bindingExtension31.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.IsAvailableCvv, true) : default((StatusLoadedObject, bool)), (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsAvailableCvv = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "IsAvailableCvv")
		});
		bindingExtension31.TypedBinding.Mode = bindingExtension31.Mode;
		bindingExtension31.TypedBinding.Converter = bindingExtension31.Converter;
		bindingExtension31.TypedBinding.ConverterParameter = bindingExtension31.ConverterParameter;
		bindingExtension31.TypedBinding.StringFormat = bindingExtension31.StringFormat;
		bindingExtension31.TypedBinding.Source = bindingExtension31.Source;
		bindingExtension31.TypedBinding.UpdateSourceEventName = bindingExtension31.UpdateSourceEventName;
		bindingExtension31.TypedBinding.FallbackValue = bindingExtension31.FallbackValue;
		bindingExtension31.TypedBinding.TargetNullValue = bindingExtension31.TargetNullValue;
		BindingBase typedBinding31 = bindingExtension31.TypedBinding;
		hybridWebView.SetBinding(VisualElement.IsVisibleProperty, typedBinding31);
		hybridWebView.SetValue(Element.AutomationIdProperty, "WVSecureComponent-DetailCard");
		verticalStackLayout2.Children.Add(hybridWebView);
		grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		staticResourceExtension10.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension23 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		Type? typeFromHandle10 = typeof(IProvideValueTarget);
		object[] array10 = new object[0 + 10];
		array10[0] = bindingExtension32;
		array10[1] = label13;
		array10[2] = grid3;
		array10[3] = verticalStackLayout2;
		array10[4] = grid4;
		array10[5] = border;
		array10[6] = grid5;
		array10[7] = scrollView;
		array10[8] = grid6;
		array10[9] = accountDetailsPage;
		object service10;
		xamlServiceProvider31.Add(typeFromHandle10, service10 = new SimpleValueTargetProvider(array10, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, accountDetailsPage));
		xamlServiceProvider31.Add(typeof(IReferenceProvider), service10);
		xamlServiceProvider31.Add(typeof(IRootObjectProvider), service10);
		xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(252, 37)));
		object converter10 = staticResourceExtension23.ProvideValue(xamlServiceProvider31);
		bindingExtension32.Converter = (IValueConverter)converter10;
		bindingExtension32.ConverterParameter = statusLoadedObject5;
		bindingExtension32.Path = "IsAvailableCvv";
		bindingExtension32.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.IsAvailableCvv, true) : default((StatusLoadedObject, bool)), (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsAvailableCvv = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "IsAvailableCvv")
		});
		bindingExtension32.TypedBinding.Mode = bindingExtension32.Mode;
		bindingExtension32.TypedBinding.Converter = bindingExtension32.Converter;
		bindingExtension32.TypedBinding.ConverterParameter = bindingExtension32.ConverterParameter;
		bindingExtension32.TypedBinding.StringFormat = bindingExtension32.StringFormat;
		bindingExtension32.TypedBinding.Source = bindingExtension32.Source;
		bindingExtension32.TypedBinding.UpdateSourceEventName = bindingExtension32.UpdateSourceEventName;
		bindingExtension32.TypedBinding.FallbackValue = bindingExtension32.FallbackValue;
		bindingExtension32.TypedBinding.TargetNullValue = bindingExtension32.TargetNullValue;
		BindingBase typedBinding32 = bindingExtension32.TypedBinding;
		label13.SetBinding(VisualElement.IsVisibleProperty, typedBinding32);
		label13.SetValue(Label.TextProperty, "Ver datos");
		label13.SetValue(View.MarginProperty, new Thickness(0.0));
		label13.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label13.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label13.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		dynamicResourceExtension22.Key = "Default60";
		XamlServiceProvider xamlServiceProvider32 = new XamlServiceProvider();
		xamlServiceProvider32.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(258, 37)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider32);
		((IDynamicResourceHandler)label13).SetDynamicResource(Label.TextColorProperty, dynamicResource22.Key);
		label13.SetValue(Label.FontSizeProperty, 16.0);
		label13.SetValue(Element.AutomationIdProperty, "LblCVVValue-AccountDetail");
		grid3.Children.Add(label13);
		label14.SetValue(Grid.ColumnProperty, 1);
		staticResourceExtension11.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension24 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider33 = new XamlServiceProvider();
		Type? typeFromHandle11 = typeof(IProvideValueTarget);
		object[] array11 = new object[0 + 10];
		array11[0] = bindingExtension33;
		array11[1] = label14;
		array11[2] = grid3;
		array11[3] = verticalStackLayout2;
		array11[4] = grid4;
		array11[5] = border;
		array11[6] = grid5;
		array11[7] = scrollView;
		array11[8] = grid6;
		array11[9] = accountDetailsPage;
		object service11;
		xamlServiceProvider33.Add(typeFromHandle11, service11 = new SimpleValueTargetProvider(array11, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, accountDetailsPage));
		xamlServiceProvider33.Add(typeof(IReferenceProvider), service11);
		xamlServiceProvider33.Add(typeof(IRootObjectProvider), service11);
		xamlServiceProvider33.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(262, 37)));
		object converter11 = staticResourceExtension24.ProvideValue(xamlServiceProvider33);
		bindingExtension33.Converter = (IValueConverter)converter11;
		bindingExtension33.ConverterParameter = statusLoadedObject6;
		bindingExtension33.Path = "IsAvailableCvv";
		bindingExtension33.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.IsAvailableCvv, true) : default((StatusLoadedObject, bool)), (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsAvailableCvv = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "IsAvailableCvv")
		});
		bindingExtension33.TypedBinding.Mode = bindingExtension33.Mode;
		bindingExtension33.TypedBinding.Converter = bindingExtension33.Converter;
		bindingExtension33.TypedBinding.ConverterParameter = bindingExtension33.ConverterParameter;
		bindingExtension33.TypedBinding.StringFormat = bindingExtension33.StringFormat;
		bindingExtension33.TypedBinding.Source = bindingExtension33.Source;
		bindingExtension33.TypedBinding.UpdateSourceEventName = bindingExtension33.UpdateSourceEventName;
		bindingExtension33.TypedBinding.FallbackValue = bindingExtension33.FallbackValue;
		bindingExtension33.TypedBinding.TargetNullValue = bindingExtension33.TargetNullValue;
		BindingBase typedBinding33 = bindingExtension33.TypedBinding;
		label14.SetBinding(VisualElement.IsVisibleProperty, typedBinding33);
		dynamicResourceExtension23.Key = "MGTNA";
		XamlServiceProvider xamlServiceProvider34 = new XamlServiceProvider();
		xamlServiceProvider34.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(263, 37)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider34);
		((IDynamicResourceHandler)label14).SetDynamicResource(Label.TextProperty, dynamicResource23.Key);
		label14.SetValue(View.MarginProperty, new Thickness(5.0, 0.0, 0.0, 0.0));
		label14.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label14.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label14.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label14.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension24.Key = "Default60";
		XamlServiceProvider xamlServiceProvider35 = new XamlServiceProvider();
		xamlServiceProvider35.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(269, 37)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider35);
		((IDynamicResourceHandler)label14).SetDynamicResource(Label.TextColorProperty, dynamicResource24.Key);
		label14.SetValue(Label.FontSizeProperty, 16.0);
		label14.SetValue(Element.AutomationIdProperty, "LblCVVValue-AccountDetail");
		grid3.Children.Add(label14);
		grid2.SetValue(Grid.ColumnProperty, 1);
		staticResourceExtension12.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension25 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider36 = new XamlServiceProvider();
		Type? typeFromHandle12 = typeof(IProvideValueTarget);
		object[] array12 = new object[0 + 10];
		array12[0] = bindingExtension34;
		array12[1] = grid2;
		array12[2] = grid3;
		array12[3] = verticalStackLayout2;
		array12[4] = grid4;
		array12[5] = border;
		array12[6] = grid5;
		array12[7] = scrollView;
		array12[8] = grid6;
		array12[9] = accountDetailsPage;
		object service12;
		xamlServiceProvider36.Add(typeFromHandle12, service12 = new SimpleValueTargetProvider(array12, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, accountDetailsPage));
		xamlServiceProvider36.Add(typeof(IReferenceProvider), service12);
		xamlServiceProvider36.Add(typeof(IRootObjectProvider), service12);
		xamlServiceProvider36.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(273, 37)));
		object converter12 = staticResourceExtension25.ProvideValue(xamlServiceProvider36);
		bindingExtension34.Converter = (IValueConverter)converter12;
		bindingExtension34.ConverterParameter = statusLoadedObject7;
		bindingExtension34.Path = "IsAvailableCvv";
		bindingExtension34.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.IsAvailableCvv, true) : default((StatusLoadedObject, bool)), (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsAvailableCvv = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "IsAvailableCvv")
		});
		bindingExtension34.TypedBinding.Mode = bindingExtension34.Mode;
		bindingExtension34.TypedBinding.Converter = bindingExtension34.Converter;
		bindingExtension34.TypedBinding.ConverterParameter = bindingExtension34.ConverterParameter;
		bindingExtension34.TypedBinding.StringFormat = bindingExtension34.StringFormat;
		bindingExtension34.TypedBinding.Source = bindingExtension34.Source;
		bindingExtension34.TypedBinding.UpdateSourceEventName = bindingExtension34.UpdateSourceEventName;
		bindingExtension34.TypedBinding.FallbackValue = bindingExtension34.FallbackValue;
		bindingExtension34.TypedBinding.TargetNullValue = bindingExtension34.TargetNullValue;
		BindingBase typedBinding34 = bindingExtension34.TypedBinding;
		grid2.SetBinding(VisualElement.IsVisibleProperty, typedBinding34);
		grid2.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid2.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid2.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		grid2.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		grid2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		staticResourceExtension13.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension26 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider37 = new XamlServiceProvider();
		Type? typeFromHandle13 = typeof(IProvideValueTarget);
		object[] array13 = new object[0 + 11];
		array13[0] = bindingExtension35;
		array13[1] = activityIndicator2;
		array13[2] = grid2;
		array13[3] = grid3;
		array13[4] = verticalStackLayout2;
		array13[5] = grid4;
		array13[6] = border;
		array13[7] = grid5;
		array13[8] = scrollView;
		array13[9] = grid6;
		array13[10] = accountDetailsPage;
		object service13;
		xamlServiceProvider37.Add(typeFromHandle13, service13 = new SimpleValueTargetProvider(array13, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[12]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope
		}, accountDetailsPage));
		xamlServiceProvider37.Add(typeof(IReferenceProvider), service13);
		xamlServiceProvider37.Add(typeof(IRootObjectProvider), service13);
		xamlServiceProvider37.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(279, 56)));
		object converter13 = staticResourceExtension26.ProvideValue(xamlServiceProvider37);
		bindingExtension35.Converter = (IValueConverter)converter13;
		bindingExtension35.ConverterParameter = statusLoadedObject8;
		bindingExtension35.Path = "IsAvailableCvv";
		bindingExtension35.TypedBinding = new TypedBinding<AccountDetailsPageViewModel, StatusLoadedObject>((AccountDetailsPageViewModel P_0) => (P_0 != null) ? (P_0.IsAvailableCvv, true) : default((StatusLoadedObject, bool)), (AccountDetailsPageViewModel P_0, StatusLoadedObject P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsAvailableCvv = P_1;
			}
		}, new Tuple<Func<AccountDetailsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountDetailsPageViewModel, object>, string>((AccountDetailsPageViewModel P_0) => P_0, "IsAvailableCvv")
		});
		bindingExtension35.TypedBinding.Mode = bindingExtension35.Mode;
		bindingExtension35.TypedBinding.Converter = bindingExtension35.Converter;
		bindingExtension35.TypedBinding.ConverterParameter = bindingExtension35.ConverterParameter;
		bindingExtension35.TypedBinding.StringFormat = bindingExtension35.StringFormat;
		bindingExtension35.TypedBinding.Source = bindingExtension35.Source;
		bindingExtension35.TypedBinding.UpdateSourceEventName = bindingExtension35.UpdateSourceEventName;
		bindingExtension35.TypedBinding.FallbackValue = bindingExtension35.FallbackValue;
		bindingExtension35.TypedBinding.TargetNullValue = bindingExtension35.TargetNullValue;
		BindingBase typedBinding35 = bindingExtension35.TypedBinding;
		activityIndicator2.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding35);
		grid2.Children.Add(activityIndicator2);
		grid3.Children.Add(grid2);
		verticalStackLayout2.Children.Add(grid3);
		grid4.Children.Add(verticalStackLayout2);
		border.SetValue(Border.ContentProperty, grid4);
		grid5.Children.Add(border);
		scrollView.Content = grid5;
		grid6.Children.Add(scrollView);
		accountDetailsPage.SetValue(ContentPage.ContentProperty, grid6);
	}
}
