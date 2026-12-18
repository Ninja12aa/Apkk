using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Controls.Converters;
using Colibri.App.Controls.Image;
using Colibri.App.Controls.List;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels;
using Colibri.App.ViewModels.Home;
using CommunityToolkit.Maui.Converters;
using CommunityToolkit.Mvvm.Input;
using FFImageLoading.Maui;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Home;

[XamlFilePath("Features/Home/HomePage.xaml")]
public class HomePage : ContentPage
{
	private readonly HomePageViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private CustomCachedImage card;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Button buttonMovements2;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Button buttonPockets;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Button buttonDetail;

	public HomePage(HomePageViewModel vm)
	{
		InitializeComponent();
		ConfigurePage();
		_vm = vm;
		BindingContext = vm;
	}

	public void ConfigurePage()
	{
		NavigationPage.SetHasNavigationBar(this, value: false);
		Shell.SetNavBarIsVisible(this, value: false);
	}

	protected override bool OnBackButtonPressed()
	{
		Dispatcher.Dispatch(() =>
		{
		});
		return true;
	}

	protected override void OnAppearing()
	{
		base.OnAppearing();
		_vm.RefreshImageProduct();
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("card")]
	[MemberNotNull("buttonMovements2")]
	[MemberNotNull("buttonPockets")]
	[MemberNotNull("buttonDetail")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		StringToImageSourceConverter value = new StringToImageSourceConverter();
		BoolToGridLengthConverter value2 = new BoolToGridLengthConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		BindingExtension bindingExtension = new BindingExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		CustomCachedImage customCachedImage = new CustomCachedImage();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		Label label = new Label();
		string value3 = "\uf05a";
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		Label label2 = new Label();
		HorizontalStackLayout horizontalStackLayout = new HorizontalStackLayout();
		BindingExtension bindingExtension8 = new BindingExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label3 = new Label();
		BindingExtension bindingExtension10 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Label label4 = new Label();
		HorizontalStackLayout horizontalStackLayout2 = new HorizontalStackLayout();
		BindingExtension bindingExtension11 = new BindingExtension();
		BindingExtension bindingExtension12 = new BindingExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
		BindingExtension bindingExtension14 = new BindingExtension();
		BindingExtension bindingExtension15 = new BindingExtension();
		string value4 = "\uf2f9";
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		FontImageSource fontImageSource = new FontImageSource();
		ImageButton imageButton = new ImageButton();
		BindingExtension bindingExtension16 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		BindingExtension bindingExtension17 = new BindingExtension();
		Label label5 = new Label();
		HorizontalStackLayout horizontalStackLayout3 = new HorizontalStackLayout();
		StackLayout stackLayout = new StackLayout();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		BindingExtension bindingExtension18 = new BindingExtension();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		BindingExtension bindingExtension19 = new BindingExtension();
		ActivityIndicator activityIndicator = new ActivityIndicator();
		Grid grid = new Grid();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		RowDefinition rowDefinition = new RowDefinition();
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension();
		BindingExtension bindingExtension20 = new BindingExtension();
		RowDefinition rowDefinition2 = new RowDefinition();
		RowDefinition rowDefinition3 = new RowDefinition();
		RowDefinition rowDefinition4 = new RowDefinition();
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension();
		BindingExtension bindingExtension21 = new BindingExtension();
		RowDefinition rowDefinition5 = new RowDefinition();
		StaticResourceExtension staticResourceExtension5 = new StaticResourceExtension();
		BindingExtension bindingExtension22 = new BindingExtension();
		RowDefinition rowDefinition6 = new RowDefinition();
		StaticResourceExtension staticResourceExtension6 = new StaticResourceExtension();
		BindingExtension bindingExtension23 = new BindingExtension();
		RowDefinition rowDefinition7 = new RowDefinition();
		StaticResourceExtension staticResourceExtension7 = new StaticResourceExtension();
		BindingExtension bindingExtension24 = new BindingExtension();
		RowDefinition rowDefinition8 = new RowDefinition();
		StaticResourceExtension staticResourceExtension8 = new StaticResourceExtension();
		BindingExtension bindingExtension25 = new BindingExtension();
		RowDefinition rowDefinition9 = new RowDefinition();
		StaticResourceExtension staticResourceExtension9 = new StaticResourceExtension();
		BindingExtension bindingExtension26 = new BindingExtension();
		RowDefinition rowDefinition10 = new RowDefinition();
		StaticResourceExtension staticResourceExtension10 = new StaticResourceExtension();
		BindingExtension bindingExtension27 = new BindingExtension();
		RowDefinition rowDefinition11 = new RowDefinition();
		RowDefinition rowDefinition12 = new RowDefinition();
		RowDefinition rowDefinition13 = new RowDefinition();
		RowDefinition rowDefinition14 = new RowDefinition();
		RowDefinition rowDefinition15 = new RowDefinition();
		RowDefinition rowDefinition16 = new RowDefinition();
		BindingExtension bindingExtension28 = new BindingExtension();
		BindingExtension bindingExtension29 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		Label label6 = new Label();
		StaticResourceExtension staticResourceExtension11 = new StaticResourceExtension();
		BindingExtension bindingExtension30 = new BindingExtension();
		StaticResourceExtension staticResourceExtension12 = new StaticResourceExtension();
		BindingExtension bindingExtension31 = new BindingExtension();
		ActivityIndicator activityIndicator2 = new ActivityIndicator();
		Grid grid2 = new Grid();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		BindingExtension bindingExtension32 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label7 = new Label();
		BindingExtension bindingExtension33 = new BindingExtension();
		BindingExtension bindingExtension34 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Label label8 = new Label();
		HorizontalStackLayout horizontalStackLayout4 = new HorizontalStackLayout();
		BindingExtension bindingExtension35 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		BoxView boxView2 = new BoxView();
		BindingExtension bindingExtension36 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label9 = new Label();
		BindingExtension bindingExtension37 = new BindingExtension();
		BindingExtension bindingExtension38 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		Label label10 = new Label();
		BindingExtension bindingExtension39 = new BindingExtension();
		StaticResourceExtension staticResourceExtension13 = new StaticResourceExtension();
		BindingExtension bindingExtension40 = new BindingExtension();
		ActivityIndicator activityIndicator3 = new ActivityIndicator();
		Grid grid3 = new Grid();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		BoxView boxView3 = new BoxView();
		BindingExtension bindingExtension41 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Label label11 = new Label();
		BindingExtension bindingExtension42 = new BindingExtension();
		BindingExtension bindingExtension43 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		Label label12 = new Label();
		BindingExtension bindingExtension44 = new BindingExtension();
		StaticResourceExtension staticResourceExtension14 = new StaticResourceExtension();
		BindingExtension bindingExtension45 = new BindingExtension();
		ActivityIndicator activityIndicator4 = new ActivityIndicator();
		Grid grid4 = new Grid();
		BindingExtension bindingExtension46 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		BoxView boxView4 = new BoxView();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Label label13 = new Label();
		BindingExtension bindingExtension47 = new BindingExtension();
		BindingExtension bindingExtension48 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		Label label14 = new Label();
		StaticResourceExtension staticResourceExtension15 = new StaticResourceExtension();
		BindingExtension bindingExtension49 = new BindingExtension();
		StaticResourceExtension staticResourceExtension16 = new StaticResourceExtension();
		BindingExtension bindingExtension50 = new BindingExtension();
		ActivityIndicator activityIndicator5 = new ActivityIndicator();
		Grid grid5 = new Grid();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		BoxView boxView5 = new BoxView();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension28 = new DynamicResourceExtension();
		Label label15 = new Label();
		BindingExtension bindingExtension51 = new BindingExtension();
		BindingExtension bindingExtension52 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer3 = new TapGestureRecognizer();
		BindingExtension bindingExtension53 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension29 = new DynamicResourceExtension();
		Label label16 = new Label();
		string value5 = "\uf0c5";
		DynamicResourceExtension dynamicResourceExtension30 = new DynamicResourceExtension();
		Label label17 = new Label();
		Grid grid6 = new Grid();
		StaticResourceExtension staticResourceExtension17 = new StaticResourceExtension();
		BindingExtension bindingExtension54 = new BindingExtension();
		StaticResourceExtension staticResourceExtension18 = new StaticResourceExtension();
		BindingExtension bindingExtension55 = new BindingExtension();
		ActivityIndicator activityIndicator6 = new ActivityIndicator();
		Grid grid7 = new Grid();
		DynamicResourceExtension dynamicResourceExtension31 = new DynamicResourceExtension();
		BoxView boxView6 = new BoxView();
		Grid grid8 = new Grid();
		StackLayout stackLayout2 = new StackLayout();
		BindingExtension bindingExtension56 = new BindingExtension();
		ActionList actionList = new ActionList();
		StackLayout stackLayout3 = new StackLayout();
		BindingExtension bindingExtension57 = new BindingExtension();
		BindingExtension bindingExtension58 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension32 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension33 = new DynamicResourceExtension();
		BindingExtension bindingExtension59 = new BindingExtension();
		Button button = new Button();
		BindingExtension bindingExtension60 = new BindingExtension();
		BindingExtension bindingExtension61 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension34 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension35 = new DynamicResourceExtension();
		BindingExtension bindingExtension62 = new BindingExtension();
		Button button2 = new Button();
		BindingExtension bindingExtension63 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension36 = new DynamicResourceExtension();
		BindingExtension bindingExtension64 = new BindingExtension();
		BindingExtension bindingExtension65 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension37 = new DynamicResourceExtension();
		Setter setter = new Setter();
		DataTrigger dataTrigger = new DataTrigger(typeof(Button));
		BindingExtension bindingExtension66 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension38 = new DynamicResourceExtension();
		Setter setter2 = new Setter();
		DataTrigger dataTrigger2 = new DataTrigger(typeof(Button));
		Style style = new Style(typeof(Button));
		Button button3 = new Button();
		StackLayout stackLayout4 = new StackLayout();
		Grid grid9 = new Grid();
		Border border = new Border();
		Grid grid10 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid11 = new Grid();
		RefreshView refreshView = new RefreshView();
		HomePage homePage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(homePage = this) ?? new NameScope());
		NameScope.SetNameScope(homePage, nameScope);
		refreshView.transientNamescope = nameScope;
		grid11.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid10.transientNamescope = nameScope;
		customCachedImage.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("card", (object)customCachedImage);
		if (customCachedImage.StyleId == null)
		{
			customCachedImage.StyleId = "card";
		}
		verticalStackLayout.transientNamescope = nameScope;
		horizontalStackLayout.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		horizontalStackLayout2.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		horizontalStackLayout3.transientNamescope = nameScope;
		tapGestureRecognizer2.transientNamescope = nameScope;
		imageButton.transientNamescope = nameScope;
		fontImageSource.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		activityIndicator.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid9.transientNamescope = nameScope;
		stackLayout2.transientNamescope = nameScope;
		grid8.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		activityIndicator2.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		label7.transientNamescope = nameScope;
		horizontalStackLayout4.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		boxView2.transientNamescope = nameScope;
		label9.transientNamescope = nameScope;
		label10.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		activityIndicator3.transientNamescope = nameScope;
		boxView3.transientNamescope = nameScope;
		label11.transientNamescope = nameScope;
		label12.transientNamescope = nameScope;
		grid4.transientNamescope = nameScope;
		activityIndicator4.transientNamescope = nameScope;
		boxView4.transientNamescope = nameScope;
		label13.transientNamescope = nameScope;
		label14.transientNamescope = nameScope;
		grid5.transientNamescope = nameScope;
		activityIndicator5.transientNamescope = nameScope;
		boxView5.transientNamescope = nameScope;
		label15.transientNamescope = nameScope;
		grid6.transientNamescope = nameScope;
		tapGestureRecognizer3.transientNamescope = nameScope;
		label16.transientNamescope = nameScope;
		label17.transientNamescope = nameScope;
		grid7.transientNamescope = nameScope;
		activityIndicator6.transientNamescope = nameScope;
		boxView6.transientNamescope = nameScope;
		stackLayout3.transientNamescope = nameScope;
		actionList.transientNamescope = nameScope;
		stackLayout4.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("buttonMovements2", (object)button);
		if (button.StyleId == null)
		{
			button.StyleId = "buttonMovements2";
		}
		button2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("buttonPockets", (object)button2);
		if (button2.StyleId == null)
		{
			button2.StyleId = "buttonPockets";
		}
		button3.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("buttonDetail", (object)button3);
		if (button3.StyleId == null)
		{
			button3.StyleId = "buttonDetail";
		}
		card = customCachedImage;
		buttonMovements2 = button;
		buttonPockets = button2;
		buttonDetail = button3;
		homePage.Resources = resourceDictionary;
		ICommunityToolkitValueConverter communityToolkitValueConverter = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("InvertedBoolConverter", communityToolkitValueConverter);
		resourceDictionary.Add("StringToImageSourceConverter", value);
		resourceDictionary.Add("BoolToGridLengthConverter", value2);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 14)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)homePage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		homePage.Resources = resourceDictionary;
		bindingExtension.Path = "IsRefreshing";
		bindingExtension.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.IsRefreshing, true) : default((bool, bool)), (HomePageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsRefreshing = P_1;
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "IsRefreshing")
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
		refreshView.SetBinding(RefreshView.IsRefreshingProperty, typedBinding);
		bindingExtension2.Path = "RefreshHomeCommand";
		bindingExtension2.TypedBinding = new TypedBinding<HomePageViewModel, ICommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.RefreshHomeCommand, true) : default((ICommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "RefreshHomeCommand")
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
		refreshView.SetBinding(RefreshView.CommandProperty, typedBinding2);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		grid10.SetValue(View.MarginProperty, new Thickness(18.0, 20.0, 18.0, 20.0));
		grid10.SetValue(Grid.RowSpacingProperty, 25.0);
		grid10.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customCachedImage.SetValue(Grid.RowProperty, 0);
		customCachedImage.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		customCachedImage.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		customCachedImage.SetValue(VisualElement.HeightRequestProperty, 140.0);
		bindingExtension3.Path = "CurrentAccount.ImageProduct";
		bindingExtension3.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).ImageProduct, true);
				}
			}
			return ((string, bool))default;
		}, (HomePageViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).ImageProduct = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "ImageProduct")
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
		customCachedImage.SetBinding(CachedImage.SourceProperty, typedBinding3);
		customCachedImage.SetValue(SemanticProperties.DescriptionProperty, "Tarjeta principal");
		customCachedImage.SetValue(CachedImage.ErrorPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
		customCachedImage.SetValue(CachedImage.LoadingPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
		customCachedImage.SetValue(Element.AutomationIdProperty, "ImageCard-Home");
		grid10.Children.Add(customCachedImage);
		verticalStackLayout.SetValue(Grid.RowProperty, 1);
		verticalStackLayout.SetValue(View.MarginProperty, new Thickness(0.0, -20.0, 0.0, 0.0));
		bindingExtension4.Path = "CurrentAccount.IsMainBalanceSectionVisible";
		bindingExtension4.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsMainBalanceSectionVisible, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsMainBalanceSectionVisible")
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
		verticalStackLayout.SetBinding(VisualElement.IsVisibleProperty, typedBinding4);
		horizontalStackLayout.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		horizontalStackLayout.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(5.0, 0.0));
		bindingExtension5.Path = "BalanceInfoCommand";
		bindingExtension5.TypedBinding = new TypedBinding<HomePageViewModel, ICommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.BalanceInfoCommand, true) : default((ICommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "BalanceInfoCommand")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding5);
		tapGestureRecognizer.SetValue(TapGestureRecognizer.CommandParameterProperty, "0");
		horizontalStackLayout.GestureRecognizers.Add(tapGestureRecognizer);
		bindingExtension6.Path = "CurrentAccount.DisplayedMainBalanceTitle";
		bindingExtension6.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).DisplayedMainBalanceTitle, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "DisplayedMainBalanceTitle")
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
		label.SetBinding(Label.TextProperty, typedBinding6);
		label.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		dynamicResourceExtension2.Key = "Default80";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(49, 33)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource2.Key);
		label.SetValue(Label.FontSizeProperty, 16.0);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(Element.AutomationIdProperty, "LblAvailableBalanceTxt-Home");
		horizontalStackLayout.Children.Add(label);
		label2.SetValue(Label.PaddingProperty, new Thickness(5.0, 5.0, 10.0, 5.0));
		label2.SetValue(Label.TextProperty, value3);
		label2.SetValue(Label.FontFamilyProperty, "FALight");
		dynamicResourceExtension3.Key = "Warning70";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(58, 33)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label2.SetValue(Label.FontSizeProperty, 15.0);
		bindingExtension7.Path = "CurrentAccount.IsBalanceTooltipVisible";
		bindingExtension7.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsBalanceTooltipVisible, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsBalanceTooltipVisible")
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
		label2.SetBinding(VisualElement.IsVisibleProperty, typedBinding7);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(Element.AutomationIdProperty, "LblInfoBalance-Home");
		horizontalStackLayout.Children.Add(label2);
		verticalStackLayout.Children.Add(horizontalStackLayout);
		bindingExtension8.Path = "CurrentAccount.Balance.IsLoaded";
		bindingExtension8.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						return (((Balance)obj).IsLoaded, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						((Balance)obj).IsLoaded = P_1;
					}
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[3]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "Balance"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount.Balance, "IsLoaded")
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
		stackLayout.SetBinding(VisualElement.IsVisibleProperty, typedBinding8);
		horizontalStackLayout2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		bindingExtension9.Path = "CurrentAccount.DisplayedMainBalanceLabel";
		bindingExtension9.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).DisplayedMainBalanceLabel, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "DisplayedMainBalanceLabel")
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
		label3.SetBinding(Label.TextProperty, typedBinding9);
		label3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label3.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(78, 40)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label3.SetValue(Label.FontSizeProperty, 35.0);
		label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label3.SetValue(Element.AutomationIdProperty, "LblBalanceValue-Home");
		horizontalStackLayout2.Children.Add(label3);
		bindingExtension10.Path = "CurrentAccount.DisplayedMainBalanceCurrency";
		bindingExtension10.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).DisplayedMainBalanceCurrency, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "DisplayedMainBalanceCurrency")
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
		label4.SetBinding(Label.TextProperty, typedBinding10);
		label4.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label4.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		label4.SetValue(View.MarginProperty, new Thickness(5.0, 0.0, 0.0, 5.0));
		dynamicResourceExtension5.Key = "Default80";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(87, 40)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label4.SetValue(Label.FontSizeProperty, 16.0);
		label4.SetValue(Element.AutomationIdProperty, "LblBalanceCurrency-Home");
		horizontalStackLayout2.Children.Add(label4);
		stackLayout.Children.Add(horizontalStackLayout2);
		horizontalStackLayout3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		horizontalStackLayout3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension11.Path = "CurrentAccount.IsBalanceRefreshVisible";
		bindingExtension11.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsBalanceRefreshVisible, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsBalanceRefreshVisible")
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
		horizontalStackLayout3.SetBinding(VisualElement.IsVisibleProperty, typedBinding11);
		bindingExtension12.Path = "CurrentAccount.CanRefreshBalance";
		bindingExtension12.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).CanRefreshBalance, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).CanRefreshBalance = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "CanRefreshBalance")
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
		horizontalStackLayout3.SetBinding(VisualElement.IsEnabledProperty, typedBinding12);
		bindingExtension13.Path = "RefreshHomeCommand";
		bindingExtension13.TypedBinding = new TypedBinding<HomePageViewModel, ICommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.RefreshHomeCommand, true) : default((ICommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "RefreshHomeCommand")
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
		tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding13);
		horizontalStackLayout3.GestureRecognizers.Add(tapGestureRecognizer2);
		bindingExtension14.Path = "CurrentAccount.CanRefreshBalance";
		bindingExtension14.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).CanRefreshBalance, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).CanRefreshBalance = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "CanRefreshBalance")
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
		imageButton.SetBinding(VisualElement.IsVisibleProperty, typedBinding14);
		imageButton.SetValue(Grid.ColumnProperty, 0);
		bindingExtension15.Path = "RefreshHomeCommand";
		bindingExtension15.TypedBinding = new TypedBinding<HomePageViewModel, ICommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.RefreshHomeCommand, true) : default((ICommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "RefreshHomeCommand")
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
		imageButton.SetBinding(ImageButton.CommandProperty, typedBinding15);
		imageButton.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		imageButton.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		imageButton.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		imageButton.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 8.0, 0.0));
		imageButton.SetValue(VisualElement.HeightRequestProperty, 12.0);
		imageButton.SetValue(VisualElement.WidthRequestProperty, 12.0);
		imageButton.SetValue(ImageButton.PaddingProperty, new Thickness(0.0));
		imageButton.SetValue(Element.AutomationIdProperty, "BtnRefreshBalance-Home");
		fontImageSource.SetValue(FontImageSource.GlyphProperty, value4);
		fontImageSource.SetValue(FontImageSource.FontFamilyProperty, "FASolid");
		fontImageSource.SetValue(FontImageSource.SizeProperty, 20.0);
		dynamicResourceExtension6.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(115, 45)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)fontImageSource).SetDynamicResource(FontImageSource.ColorProperty, dynamicResource6.Key);
		imageButton.SetValue(ImageButton.SourceProperty, fontImageSource);
		horizontalStackLayout3.Children.Add(imageButton);
		label5.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label5.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label5.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		bindingExtension16.Path = "CurrentAccount.Balance.LastDateUpdate";
		bindingExtension16.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						return (((Balance)obj).LastDateUpdate, true);
					}
				}
			}
			return ((string, bool))default;
		}, (HomePageViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						((Balance)obj).LastDateUpdate = P_1;
					}
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[3]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "Balance"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount.Balance, "LastDateUpdate")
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
		label5.SetBinding(Label.TextProperty, typedBinding16);
		label5.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		dynamicResourceExtension7.Key = "Default60";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(124, 37)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label5.SetValue(Label.FontSizeProperty, 10.0);
		label5.SetValue(Element.AutomationIdProperty, "LblLastDateBalance-Home");
		bindingExtension17.Path = "ActiveLastUpdateBalance";
		bindingExtension17.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.ActiveLastUpdateBalance, true) : default((bool, bool)), (HomePageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ActiveLastUpdateBalance = P_1;
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "ActiveLastUpdateBalance")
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
		label5.SetBinding(VisualElement.IsVisibleProperty, typedBinding17);
		horizontalStackLayout3.Children.Add(label5);
		stackLayout.Children.Add(horizontalStackLayout3);
		verticalStackLayout.Children.Add(stackLayout);
		staticResourceExtension.Key = "InvertedBoolConverter";
		bindingExtension18.Converter = communityToolkitValueConverter;
		bindingExtension18.Path = "CurrentAccount.Balance.IsLoaded";
		bindingExtension18.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						return (((Balance)obj).IsLoaded, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						((Balance)obj).IsLoaded = P_1;
					}
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[3]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "Balance"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount.Balance, "IsLoaded")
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
		grid.SetBinding(VisualElement.IsVisibleProperty, typedBinding18);
		grid.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		grid.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		staticResourceExtension2.Key = "InvertedBoolConverter";
		bindingExtension19.Converter = communityToolkitValueConverter;
		bindingExtension19.Path = "CurrentAccount.Balance.IsLoaded";
		bindingExtension19.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						return (((Balance)obj).IsLoaded, true);
					}
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					obj = ((Account)obj).Balance;
					if (obj != null)
					{
						((Balance)obj).IsLoaded = P_1;
					}
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[3]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "Balance"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount.Balance, "IsLoaded")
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
		activityIndicator.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding19);
		grid.Children.Add(activityIndicator);
		verticalStackLayout.Children.Add(grid);
		grid10.Children.Add(verticalStackLayout);
		dynamicResourceExtension8.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(145, 25)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource8.Key);
		border.SetValue(Border.PaddingProperty, new Thickness(15.0));
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(Grid.RowProperty, 2);
		grid9.SetValue(View.MarginProperty, new Thickness(0.0));
		grid9.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		rowDefinition.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid9.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition);
		staticResourceExtension3.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension19 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 9];
		array[0] = bindingExtension20;
		array[1] = rowDefinition2;
		array[2] = grid9;
		array[3] = border;
		array[4] = grid10;
		array[5] = scrollView;
		array[6] = grid11;
		array[7] = refreshView;
		array[8] = homePage;
		object service;
		xamlServiceProvider9.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, homePage));
		xamlServiceProvider9.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider9.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(153, 48)));
		object converter = staticResourceExtension19.ProvideValue(xamlServiceProvider9);
		bindingExtension20.Converter = (IValueConverter)converter;
		bindingExtension20.Path = "IsVisibleHomeOptions";
		bindingExtension20.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleHomeOptions, true) : default((bool, bool)), (HomePageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleHomeOptions = P_1;
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "IsVisibleHomeOptions")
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
		rowDefinition2.SetBinding(RowDefinition.HeightProperty, typedBinding20);
		((DefinitionCollection<RowDefinition>)grid9.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition2);
		rowDefinition3.SetValue(RowDefinition.HeightProperty, GridLength.Star);
		((DefinitionCollection<RowDefinition>)grid9.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition3);
		stackLayout2.SetValue(Grid.RowProperty, 0);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		grid8.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid8.SetValue(View.MarginProperty, new Thickness(0.0));
		grid8.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Star)));
		rowDefinition4.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition4);
		staticResourceExtension4.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension20 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 11];
		array2[0] = bindingExtension21;
		array2[1] = rowDefinition5;
		array2[2] = grid8;
		array2[3] = stackLayout2;
		array2[4] = grid9;
		array2[5] = border;
		array2[6] = grid10;
		array2[7] = scrollView;
		array2[8] = grid11;
		array2[9] = refreshView;
		array2[10] = homePage;
		object service2;
		xamlServiceProvider10.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, homePage));
		xamlServiceProvider10.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider10.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(166, 56)));
		object converter2 = staticResourceExtension20.ProvideValue(xamlServiceProvider10);
		bindingExtension21.Converter = (IValueConverter)converter2;
		bindingExtension21.Path = "CurrentAccount.HasActivePockets";
		bindingExtension21.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasActivePockets, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasActivePockets")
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
		rowDefinition5.SetBinding(RowDefinition.HeightProperty, typedBinding21);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition5);
		staticResourceExtension5.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension21 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 11];
		array3[0] = bindingExtension22;
		array3[1] = rowDefinition6;
		array3[2] = grid8;
		array3[3] = stackLayout2;
		array3[4] = grid9;
		array3[5] = border;
		array3[6] = grid10;
		array3[7] = scrollView;
		array3[8] = grid11;
		array3[9] = refreshView;
		array3[10] = homePage;
		object service3;
		xamlServiceProvider11.Add(typeFromHandle3, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, homePage));
		xamlServiceProvider11.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider11.Add(typeof(IRootObjectProvider), service3);
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(167, 56)));
		object converter3 = staticResourceExtension21.ProvideValue(xamlServiceProvider11);
		bindingExtension22.Converter = (IValueConverter)converter3;
		bindingExtension22.Path = "CurrentAccount.HasActivePockets";
		bindingExtension22.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasActivePockets, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasActivePockets")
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
		rowDefinition6.SetBinding(RowDefinition.HeightProperty, typedBinding22);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition6);
		staticResourceExtension6.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension22 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IProvideValueTarget);
		object[] array4 = new object[0 + 11];
		array4[0] = bindingExtension23;
		array4[1] = rowDefinition7;
		array4[2] = grid8;
		array4[3] = stackLayout2;
		array4[4] = grid9;
		array4[5] = border;
		array4[6] = grid10;
		array4[7] = scrollView;
		array4[8] = grid11;
		array4[9] = refreshView;
		array4[10] = homePage;
		object service4;
		xamlServiceProvider12.Add(typeFromHandle4, service4 = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, homePage));
		xamlServiceProvider12.Add(typeof(IReferenceProvider), service4);
		xamlServiceProvider12.Add(typeof(IRootObjectProvider), service4);
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(168, 56)));
		object converter4 = staticResourceExtension22.ProvideValue(xamlServiceProvider12);
		bindingExtension23.Converter = (IValueConverter)converter4;
		bindingExtension23.Path = "CurrentAccount.HasActivePockets";
		bindingExtension23.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasActivePockets, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasActivePockets")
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
		rowDefinition7.SetBinding(RowDefinition.HeightProperty, typedBinding23);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition7);
		staticResourceExtension7.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension23 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle5 = typeof(IProvideValueTarget);
		object[] array5 = new object[0 + 11];
		array5[0] = bindingExtension24;
		array5[1] = rowDefinition8;
		array5[2] = grid8;
		array5[3] = stackLayout2;
		array5[4] = grid9;
		array5[5] = border;
		array5[6] = grid10;
		array5[7] = scrollView;
		array5[8] = grid11;
		array5[9] = refreshView;
		array5[10] = homePage;
		object service5;
		xamlServiceProvider13.Add(typeFromHandle5, service5 = new SimpleValueTargetProvider(array5, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, homePage));
		xamlServiceProvider13.Add(typeof(IReferenceProvider), service5);
		xamlServiceProvider13.Add(typeof(IRootObjectProvider), service5);
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(169, 56)));
		object converter5 = staticResourceExtension23.ProvideValue(xamlServiceProvider13);
		bindingExtension24.Converter = (IValueConverter)converter5;
		bindingExtension24.Path = "CurrentAccount.HasDepositDate";
		bindingExtension24.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasDepositDate, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasDepositDate = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasDepositDate")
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
		rowDefinition8.SetBinding(RowDefinition.HeightProperty, typedBinding24);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition8);
		staticResourceExtension8.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension24 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		Type? typeFromHandle6 = typeof(IProvideValueTarget);
		object[] array6 = new object[0 + 11];
		array6[0] = bindingExtension25;
		array6[1] = rowDefinition9;
		array6[2] = grid8;
		array6[3] = stackLayout2;
		array6[4] = grid9;
		array6[5] = border;
		array6[6] = grid10;
		array6[7] = scrollView;
		array6[8] = grid11;
		array6[9] = refreshView;
		array6[10] = homePage;
		object service6;
		xamlServiceProvider14.Add(typeFromHandle6, service6 = new SimpleValueTargetProvider(array6, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, homePage));
		xamlServiceProvider14.Add(typeof(IReferenceProvider), service6);
		xamlServiceProvider14.Add(typeof(IRootObjectProvider), service6);
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(170, 56)));
		object converter6 = staticResourceExtension24.ProvideValue(xamlServiceProvider14);
		bindingExtension25.Converter = (IValueConverter)converter6;
		bindingExtension25.Path = "CurrentAccount.HasDepositDate";
		bindingExtension25.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasDepositDate, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasDepositDate = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasDepositDate")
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
		rowDefinition9.SetBinding(RowDefinition.HeightProperty, typedBinding25);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition9);
		staticResourceExtension9.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension25 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		Type? typeFromHandle7 = typeof(IProvideValueTarget);
		object[] array7 = new object[0 + 11];
		array7[0] = bindingExtension26;
		array7[1] = rowDefinition10;
		array7[2] = grid8;
		array7[3] = stackLayout2;
		array7[4] = grid9;
		array7[5] = border;
		array7[6] = grid10;
		array7[7] = scrollView;
		array7[8] = grid11;
		array7[9] = refreshView;
		array7[10] = homePage;
		object service7;
		xamlServiceProvider15.Add(typeFromHandle7, service7 = new SimpleValueTargetProvider(array7, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, homePage));
		xamlServiceProvider15.Add(typeof(IReferenceProvider), service7);
		xamlServiceProvider15.Add(typeof(IRootObjectProvider), service7);
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(171, 56)));
		object converter7 = staticResourceExtension25.ProvideValue(xamlServiceProvider15);
		bindingExtension26.Converter = (IValueConverter)converter7;
		bindingExtension26.Path = "CurrentAccount.HasGroup";
		bindingExtension26.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasGroup, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasGroup = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasGroup")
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
		rowDefinition10.SetBinding(RowDefinition.HeightProperty, typedBinding26);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition10);
		staticResourceExtension10.Key = "BoolToGridLengthConverter";
		StaticResourceExtension staticResourceExtension26 = new StaticResourceExtension
		{
			Key = "BoolToGridLengthConverter"
		};
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		Type? typeFromHandle8 = typeof(IProvideValueTarget);
		object[] array8 = new object[0 + 11];
		array8[0] = bindingExtension27;
		array8[1] = rowDefinition11;
		array8[2] = grid8;
		array8[3] = stackLayout2;
		array8[4] = grid9;
		array8[5] = border;
		array8[6] = grid10;
		array8[7] = scrollView;
		array8[8] = grid11;
		array8[9] = refreshView;
		array8[10] = homePage;
		object service8;
		xamlServiceProvider16.Add(typeFromHandle8, service8 = new SimpleValueTargetProvider(array8, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, homePage));
		xamlServiceProvider16.Add(typeof(IReferenceProvider), service8);
		xamlServiceProvider16.Add(typeof(IRootObjectProvider), service8);
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(172, 56)));
		object converter8 = staticResourceExtension26.ProvideValue(xamlServiceProvider16);
		bindingExtension27.Converter = (IValueConverter)converter8;
		bindingExtension27.Path = "CurrentAccount.HasGroup";
		bindingExtension27.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasGroup, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasGroup = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasGroup")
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
		rowDefinition11.SetBinding(RowDefinition.HeightProperty, typedBinding27);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition11);
		rowDefinition12.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition12);
		rowDefinition13.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition13);
		rowDefinition14.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition14);
		rowDefinition15.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition15);
		rowDefinition16.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid8.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition16);
		label6.SetValue(Grid.RowProperty, 0);
		label6.SetValue(Grid.ColumnSpanProperty, 2);
		label6.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		bindingExtension28.Path = "CurrentAccount.IsLoaded";
		bindingExtension28.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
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
		label6.SetBinding(VisualElement.IsVisibleProperty, typedBinding28);
		bindingExtension29.Path = "CurrentAccount.Alias";
		bindingExtension29.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).Alias, true);
				}
			}
			return ((string, bool))default;
		}, (HomePageViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).Alias = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "Alias")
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
		label6.SetBinding(Label.TextProperty, typedBinding29);
		dynamicResourceExtension9.Key = "Default80";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(185, 44)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
		label6.SetValue(Label.FontSizeProperty, 20.0);
		label6.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label6.SetValue(Element.AutomationIdProperty, "LblNickName-Home");
		grid8.Children.Add(label6);
		staticResourceExtension11.Key = "InvertedBoolConverter";
		bindingExtension30.Converter = communityToolkitValueConverter;
		bindingExtension30.Path = "CurrentAccount.IsLoaded";
		bindingExtension30.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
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
		grid2.SetBinding(VisualElement.IsVisibleProperty, typedBinding30);
		grid2.SetValue(Grid.RowProperty, 0);
		grid2.SetValue(Grid.ColumnSpanProperty, 2);
		grid2.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid2.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid2.SetValue(View.MarginProperty, new Thickness(20.0, 20.0));
		grid2.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		grid2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		grid2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		staticResourceExtension12.Key = "InvertedBoolConverter";
		bindingExtension31.Converter = communityToolkitValueConverter;
		bindingExtension31.Path = "CurrentAccount.IsLoaded";
		bindingExtension31.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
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
		activityIndicator2.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding31);
		grid2.Children.Add(activityIndicator2);
		grid8.Children.Add(grid2);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(Grid.ColumnSpanProperty, 2);
		boxView.SetValue(View.MarginProperty, new Thickness(0.0));
		dynamicResourceExtension10.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(205, 46)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource10.Key);
		grid8.Children.Add(boxView);
		label7.SetValue(Grid.RowProperty, 2);
		bindingExtension32.Path = "CurrentAccount.IsPocketsSectionVisible";
		bindingExtension32.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsPocketsSectionVisible, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsPocketsSectionVisible")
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
		label7.SetBinding(VisualElement.IsVisibleProperty, typedBinding32);
		label7.SetValue(Grid.ColumnProperty, 0);
		label7.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension11.Key = "LBTAMP";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(211, 41)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextProperty, dynamicResource11.Key);
		label7.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension12.Key = "Default60";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(213, 41)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label7.SetValue(Label.FontSizeProperty, 16.0);
		label7.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		label7.SetValue(Element.AutomationIdProperty, "LblPocketsAccumulated-Home");
		grid8.Children.Add(label7);
		horizontalStackLayout4.SetValue(Grid.RowProperty, 2);
		horizontalStackLayout4.SetValue(Grid.ColumnProperty, 1);
		horizontalStackLayout4.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		bindingExtension33.Path = "CurrentAccount.IsPocketsSectionVisible";
		bindingExtension33.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsPocketsSectionVisible, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsPocketsSectionVisible")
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
		horizontalStackLayout4.SetBinding(VisualElement.IsVisibleProperty, typedBinding33);
		horizontalStackLayout4.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		horizontalStackLayout4.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		bindingExtension34.Path = "CurrentAccount.DisplayedPocketsSectionBalanceLabel";
		bindingExtension34.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).DisplayedPocketsSectionBalanceLabel, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "DisplayedPocketsSectionBalanceLabel")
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
		label8.SetBinding(Label.TextProperty, typedBinding34);
		label8.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label8.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension13.Key = "Default60";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(229, 48)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
		label8.SetValue(Label.FontSizeProperty, 16.0);
		label8.SetValue(Element.AutomationIdProperty, "LblPocketsAccumulatedValue-Home");
		horizontalStackLayout4.Children.Add(label8);
		grid8.Children.Add(horizontalStackLayout4);
		boxView2.SetValue(Grid.RowProperty, 3);
		boxView2.SetValue(Grid.ColumnSpanProperty, 2);
		boxView2.SetValue(View.MarginProperty, new Thickness(0.0));
		bindingExtension35.Path = "CurrentAccount.IsPocketsSectionVisible";
		bindingExtension35.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsPocketsSectionVisible, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsPocketsSectionVisible")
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
		boxView2.SetBinding(VisualElement.IsVisibleProperty, typedBinding35);
		dynamicResourceExtension14.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(239, 47)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)boxView2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource14.Key);
		grid8.Children.Add(boxView2);
		label9.SetValue(Grid.RowProperty, 4);
		bindingExtension36.Path = "CurrentAccount.HasDepositDate";
		bindingExtension36.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasDepositDate, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasDepositDate = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasDepositDate")
		});
		bindingExtension36.TypedBinding.Mode = bindingExtension36.Mode;
		bindingExtension36.TypedBinding.Converter = bindingExtension36.Converter;
		bindingExtension36.TypedBinding.ConverterParameter = bindingExtension36.ConverterParameter;
		bindingExtension36.TypedBinding.StringFormat = bindingExtension36.StringFormat;
		bindingExtension36.TypedBinding.Source = bindingExtension36.Source;
		bindingExtension36.TypedBinding.UpdateSourceEventName = bindingExtension36.UpdateSourceEventName;
		bindingExtension36.TypedBinding.FallbackValue = bindingExtension36.FallbackValue;
		bindingExtension36.TypedBinding.TargetNullValue = bindingExtension36.TargetNullValue;
		BindingBase typedBinding36 = bindingExtension36.TypedBinding;
		label9.SetBinding(VisualElement.IsVisibleProperty, typedBinding36);
		label9.SetValue(Grid.ColumnProperty, 0);
		label9.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension15.Key = "LBTDD";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(245, 44)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextProperty, dynamicResource15.Key);
		label9.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension16.Key = "Default60";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(247, 44)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label9.SetValue(Label.FontSizeProperty, 16.0);
		label9.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		label9.SetValue(Element.AutomationIdProperty, "LblDepositeDate-Home");
		grid8.Children.Add(label9);
		label10.SetValue(Grid.RowProperty, 4);
		label10.SetValue(Grid.ColumnProperty, 1);
		label10.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		bindingExtension37.Path = "CurrentAccount.HasDepositDate";
		bindingExtension37.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasDepositDate, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasDepositDate = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasDepositDate")
		});
		bindingExtension37.TypedBinding.Mode = bindingExtension37.Mode;
		bindingExtension37.TypedBinding.Converter = bindingExtension37.Converter;
		bindingExtension37.TypedBinding.ConverterParameter = bindingExtension37.ConverterParameter;
		bindingExtension37.TypedBinding.StringFormat = bindingExtension37.StringFormat;
		bindingExtension37.TypedBinding.Source = bindingExtension37.Source;
		bindingExtension37.TypedBinding.UpdateSourceEventName = bindingExtension37.UpdateSourceEventName;
		bindingExtension37.TypedBinding.FallbackValue = bindingExtension37.FallbackValue;
		bindingExtension37.TypedBinding.TargetNullValue = bindingExtension37.TargetNullValue;
		BindingBase typedBinding37 = bindingExtension37.TypedBinding;
		label10.SetBinding(VisualElement.IsVisibleProperty, typedBinding37);
		label10.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension38.Path = "CurrentAccount.PayingDateLabel";
		bindingExtension38.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).PayingDateLabel, true);
				}
			}
			return ((string, bool))default;
		}, (HomePageViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).PayingDateLabel = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "PayingDateLabel")
		});
		bindingExtension38.TypedBinding.Mode = bindingExtension38.Mode;
		bindingExtension38.TypedBinding.Converter = bindingExtension38.Converter;
		bindingExtension38.TypedBinding.ConverterParameter = bindingExtension38.ConverterParameter;
		bindingExtension38.TypedBinding.StringFormat = bindingExtension38.StringFormat;
		bindingExtension38.TypedBinding.Source = bindingExtension38.Source;
		bindingExtension38.TypedBinding.UpdateSourceEventName = bindingExtension38.UpdateSourceEventName;
		bindingExtension38.TypedBinding.FallbackValue = bindingExtension38.FallbackValue;
		bindingExtension38.TypedBinding.TargetNullValue = bindingExtension38.TargetNullValue;
		BindingBase typedBinding38 = bindingExtension38.TypedBinding;
		label10.SetBinding(Label.TextProperty, typedBinding38);
		label10.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label10.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label10.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension17.Key = "Default60";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(261, 44)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource17.Key);
		label10.SetValue(Label.FontSizeProperty, 16.0);
		label10.SetValue(Element.AutomationIdProperty, "LblDepositeDateValue-Home");
		grid8.Children.Add(label10);
		bindingExtension39.Path = "CurrentAccount.HasDepositDate";
		bindingExtension39.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasDepositDate, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasDepositDate = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasDepositDate")
		});
		bindingExtension39.TypedBinding.Mode = bindingExtension39.Mode;
		bindingExtension39.TypedBinding.Converter = bindingExtension39.Converter;
		bindingExtension39.TypedBinding.ConverterParameter = bindingExtension39.ConverterParameter;
		bindingExtension39.TypedBinding.StringFormat = bindingExtension39.StringFormat;
		bindingExtension39.TypedBinding.Source = bindingExtension39.Source;
		bindingExtension39.TypedBinding.UpdateSourceEventName = bindingExtension39.UpdateSourceEventName;
		bindingExtension39.TypedBinding.FallbackValue = bindingExtension39.FallbackValue;
		bindingExtension39.TypedBinding.TargetNullValue = bindingExtension39.TargetNullValue;
		BindingBase typedBinding39 = bindingExtension39.TypedBinding;
		grid3.SetBinding(VisualElement.IsVisibleProperty, typedBinding39);
		grid3.SetValue(Grid.RowProperty, 4);
		grid3.SetValue(Grid.ColumnProperty, 2);
		grid3.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid3.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid3.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 18.0, 0.0));
		grid3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid3.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		grid3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		staticResourceExtension13.Key = "InvertedBoolConverter";
		bindingExtension40.Converter = communityToolkitValueConverter;
		bindingExtension40.Path = "CurrentAccount.IsLoaded";
		bindingExtension40.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension40.TypedBinding.Mode = bindingExtension40.Mode;
		bindingExtension40.TypedBinding.Converter = bindingExtension40.Converter;
		bindingExtension40.TypedBinding.ConverterParameter = bindingExtension40.ConverterParameter;
		bindingExtension40.TypedBinding.StringFormat = bindingExtension40.StringFormat;
		bindingExtension40.TypedBinding.Source = bindingExtension40.Source;
		bindingExtension40.TypedBinding.UpdateSourceEventName = bindingExtension40.UpdateSourceEventName;
		bindingExtension40.TypedBinding.FallbackValue = bindingExtension40.FallbackValue;
		bindingExtension40.TypedBinding.TargetNullValue = bindingExtension40.TargetNullValue;
		BindingBase typedBinding40 = bindingExtension40.TypedBinding;
		activityIndicator3.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding40);
		grid3.Children.Add(activityIndicator3);
		grid8.Children.Add(grid3);
		boxView3.SetValue(Grid.RowProperty, 5);
		boxView3.SetValue(Grid.ColumnSpanProperty, 2);
		boxView3.SetValue(View.MarginProperty, new Thickness(0.0));
		dynamicResourceExtension18.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(280, 46)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)boxView3).SetDynamicResource(VisualElement.StyleProperty, dynamicResource18.Key);
		grid8.Children.Add(boxView3);
		label11.SetValue(Grid.RowProperty, 6);
		label11.SetValue(Grid.ColumnProperty, 0);
		label11.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		bindingExtension41.Path = "CurrentAccount.HasGroup";
		bindingExtension41.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasGroup, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasGroup = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasGroup")
		});
		bindingExtension41.TypedBinding.Mode = bindingExtension41.Mode;
		bindingExtension41.TypedBinding.Converter = bindingExtension41.Converter;
		bindingExtension41.TypedBinding.ConverterParameter = bindingExtension41.ConverterParameter;
		bindingExtension41.TypedBinding.StringFormat = bindingExtension41.StringFormat;
		bindingExtension41.TypedBinding.Source = bindingExtension41.Source;
		bindingExtension41.TypedBinding.UpdateSourceEventName = bindingExtension41.UpdateSourceEventName;
		bindingExtension41.TypedBinding.FallbackValue = bindingExtension41.FallbackValue;
		bindingExtension41.TypedBinding.TargetNullValue = bindingExtension41.TargetNullValue;
		BindingBase typedBinding41 = bindingExtension41.TypedBinding;
		label11.SetBinding(VisualElement.IsVisibleProperty, typedBinding41);
		label11.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension19.Key = "LBTG";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(287, 44)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextProperty, dynamicResource19.Key);
		label11.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		dynamicResourceExtension20.Key = "Default60";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(289, 44)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider28);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
		label11.SetValue(Label.FontSizeProperty, 16.0);
		label11.SetValue(Element.AutomationIdProperty, "LblGroup-Home");
		grid8.Children.Add(label11);
		label12.SetValue(Grid.RowProperty, 6);
		label12.SetValue(Grid.ColumnProperty, 1);
		label12.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		bindingExtension42.Path = "CurrentAccount.HasGroup";
		bindingExtension42.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasGroup, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasGroup = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasGroup")
		});
		bindingExtension42.TypedBinding.Mode = bindingExtension42.Mode;
		bindingExtension42.TypedBinding.Converter = bindingExtension42.Converter;
		bindingExtension42.TypedBinding.ConverterParameter = bindingExtension42.ConverterParameter;
		bindingExtension42.TypedBinding.StringFormat = bindingExtension42.StringFormat;
		bindingExtension42.TypedBinding.Source = bindingExtension42.Source;
		bindingExtension42.TypedBinding.UpdateSourceEventName = bindingExtension42.UpdateSourceEventName;
		bindingExtension42.TypedBinding.FallbackValue = bindingExtension42.FallbackValue;
		bindingExtension42.TypedBinding.TargetNullValue = bindingExtension42.TargetNullValue;
		BindingBase typedBinding42 = bindingExtension42.TypedBinding;
		label12.SetBinding(VisualElement.IsVisibleProperty, typedBinding42);
		bindingExtension43.Path = "CurrentAccount.CardGroupDescription";
		bindingExtension43.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).CardGroupDescription, true);
				}
			}
			return ((string, bool))default;
		}, (HomePageViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).CardGroupDescription = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "CardGroupDescription")
		});
		bindingExtension43.TypedBinding.Mode = bindingExtension43.Mode;
		bindingExtension43.TypedBinding.Converter = bindingExtension43.Converter;
		bindingExtension43.TypedBinding.ConverterParameter = bindingExtension43.ConverterParameter;
		bindingExtension43.TypedBinding.StringFormat = bindingExtension43.StringFormat;
		bindingExtension43.TypedBinding.Source = bindingExtension43.Source;
		bindingExtension43.TypedBinding.UpdateSourceEventName = bindingExtension43.UpdateSourceEventName;
		bindingExtension43.TypedBinding.FallbackValue = bindingExtension43.FallbackValue;
		bindingExtension43.TypedBinding.TargetNullValue = bindingExtension43.TargetNullValue;
		BindingBase typedBinding43 = bindingExtension43.TypedBinding;
		label12.SetBinding(Label.TextProperty, typedBinding43);
		label12.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label12.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label12.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label12.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension21.Key = "Default60";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(302, 44)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider29);
		((IDynamicResourceHandler)label12).SetDynamicResource(Label.TextColorProperty, dynamicResource21.Key);
		label12.SetValue(Label.FontSizeProperty, 16.0);
		label12.SetValue(Element.AutomationIdProperty, "LblGroupValue-Home");
		grid8.Children.Add(label12);
		bindingExtension44.Path = "CurrentAccount.HasGroup";
		bindingExtension44.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasGroup, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasGroup = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasGroup")
		});
		bindingExtension44.TypedBinding.Mode = bindingExtension44.Mode;
		bindingExtension44.TypedBinding.Converter = bindingExtension44.Converter;
		bindingExtension44.TypedBinding.ConverterParameter = bindingExtension44.ConverterParameter;
		bindingExtension44.TypedBinding.StringFormat = bindingExtension44.StringFormat;
		bindingExtension44.TypedBinding.Source = bindingExtension44.Source;
		bindingExtension44.TypedBinding.UpdateSourceEventName = bindingExtension44.UpdateSourceEventName;
		bindingExtension44.TypedBinding.FallbackValue = bindingExtension44.FallbackValue;
		bindingExtension44.TypedBinding.TargetNullValue = bindingExtension44.TargetNullValue;
		BindingBase typedBinding44 = bindingExtension44.TypedBinding;
		grid4.SetBinding(VisualElement.IsVisibleProperty, typedBinding44);
		grid4.SetValue(Grid.RowProperty, 6);
		grid4.SetValue(Grid.ColumnProperty, 2);
		grid4.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid4.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid4.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 18.0, 0.0));
		grid4.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		grid4.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		staticResourceExtension14.Key = "InvertedBoolConverter";
		bindingExtension45.Converter = communityToolkitValueConverter;
		bindingExtension45.Path = "CurrentAccount.IsLoaded";
		bindingExtension45.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension45.TypedBinding.Mode = bindingExtension45.Mode;
		bindingExtension45.TypedBinding.Converter = bindingExtension45.Converter;
		bindingExtension45.TypedBinding.ConverterParameter = bindingExtension45.ConverterParameter;
		bindingExtension45.TypedBinding.StringFormat = bindingExtension45.StringFormat;
		bindingExtension45.TypedBinding.Source = bindingExtension45.Source;
		bindingExtension45.TypedBinding.UpdateSourceEventName = bindingExtension45.UpdateSourceEventName;
		bindingExtension45.TypedBinding.FallbackValue = bindingExtension45.FallbackValue;
		bindingExtension45.TypedBinding.TargetNullValue = bindingExtension45.TargetNullValue;
		BindingBase typedBinding45 = bindingExtension45.TypedBinding;
		activityIndicator4.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding45);
		grid4.Children.Add(activityIndicator4);
		grid8.Children.Add(grid4);
		bindingExtension46.Path = "CurrentAccount.HasGroup";
		bindingExtension46.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasGroup, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).HasGroup = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasGroup")
		});
		bindingExtension46.TypedBinding.Mode = bindingExtension46.Mode;
		bindingExtension46.TypedBinding.Converter = bindingExtension46.Converter;
		bindingExtension46.TypedBinding.ConverterParameter = bindingExtension46.ConverterParameter;
		bindingExtension46.TypedBinding.StringFormat = bindingExtension46.StringFormat;
		bindingExtension46.TypedBinding.Source = bindingExtension46.Source;
		bindingExtension46.TypedBinding.UpdateSourceEventName = bindingExtension46.UpdateSourceEventName;
		bindingExtension46.TypedBinding.FallbackValue = bindingExtension46.FallbackValue;
		bindingExtension46.TypedBinding.TargetNullValue = bindingExtension46.TargetNullValue;
		BindingBase typedBinding46 = bindingExtension46.TypedBinding;
		boxView4.SetBinding(VisualElement.IsVisibleProperty, typedBinding46);
		boxView4.SetValue(Grid.RowProperty, 7);
		boxView4.SetValue(Grid.ColumnSpanProperty, 2);
		boxView4.SetValue(View.MarginProperty, new Thickness(0.0));
		dynamicResourceExtension22.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(321, 46)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider30);
		((IDynamicResourceHandler)boxView4).SetDynamicResource(VisualElement.StyleProperty, dynamicResource22.Key);
		grid8.Children.Add(boxView4);
		label13.SetValue(Grid.RowProperty, 8);
		label13.SetValue(Grid.ColumnProperty, 0);
		label13.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label13.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension23.Key = "LBTNC";
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(327, 44)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider31);
		((IDynamicResourceHandler)label13).SetDynamicResource(Label.TextProperty, dynamicResource23.Key);
		label13.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		dynamicResourceExtension24.Key = "Default60";
		XamlServiceProvider xamlServiceProvider32 = new XamlServiceProvider();
		xamlServiceProvider32.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(329, 44)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider32);
		((IDynamicResourceHandler)label13).SetDynamicResource(Label.TextColorProperty, dynamicResource24.Key);
		label13.SetValue(Label.FontSizeProperty, 16.0);
		label13.SetValue(Element.AutomationIdProperty, "LblCard-Home");
		grid8.Children.Add(label13);
		label14.SetValue(Grid.RowProperty, 8);
		label14.SetValue(Grid.ColumnProperty, 1);
		label14.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		bindingExtension47.Path = "CurrentAccount.IsLoaded";
		bindingExtension47.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension47.TypedBinding.Mode = bindingExtension47.Mode;
		bindingExtension47.TypedBinding.Converter = bindingExtension47.Converter;
		bindingExtension47.TypedBinding.ConverterParameter = bindingExtension47.ConverterParameter;
		bindingExtension47.TypedBinding.StringFormat = bindingExtension47.StringFormat;
		bindingExtension47.TypedBinding.Source = bindingExtension47.Source;
		bindingExtension47.TypedBinding.UpdateSourceEventName = bindingExtension47.UpdateSourceEventName;
		bindingExtension47.TypedBinding.FallbackValue = bindingExtension47.FallbackValue;
		bindingExtension47.TypedBinding.TargetNullValue = bindingExtension47.TargetNullValue;
		BindingBase typedBinding47 = bindingExtension47.TypedBinding;
		label14.SetBinding(VisualElement.IsVisibleProperty, typedBinding47);
		bindingExtension48.Path = "CurrentAccount.Masked";
		bindingExtension48.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).Masked, true);
				}
			}
			return ((string, bool))default;
		}, (HomePageViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).Masked = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "Masked")
		});
		bindingExtension48.TypedBinding.Mode = bindingExtension48.Mode;
		bindingExtension48.TypedBinding.Converter = bindingExtension48.Converter;
		bindingExtension48.TypedBinding.ConverterParameter = bindingExtension48.ConverterParameter;
		bindingExtension48.TypedBinding.StringFormat = bindingExtension48.StringFormat;
		bindingExtension48.TypedBinding.Source = bindingExtension48.Source;
		bindingExtension48.TypedBinding.UpdateSourceEventName = bindingExtension48.UpdateSourceEventName;
		bindingExtension48.TypedBinding.FallbackValue = bindingExtension48.FallbackValue;
		bindingExtension48.TypedBinding.TargetNullValue = bindingExtension48.TargetNullValue;
		BindingBase typedBinding48 = bindingExtension48.TypedBinding;
		label14.SetBinding(Label.TextProperty, typedBinding48);
		label14.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label14.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label14.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension25.Key = "Default60";
		XamlServiceProvider xamlServiceProvider33 = new XamlServiceProvider();
		xamlServiceProvider33.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(341, 44)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider33);
		((IDynamicResourceHandler)label14).SetDynamicResource(Label.TextColorProperty, dynamicResource25.Key);
		label14.SetValue(Label.FontSizeProperty, 16.0);
		label14.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label14.SetValue(Element.AutomationIdProperty, "LblCardValue-Home");
		grid8.Children.Add(label14);
		staticResourceExtension15.Key = "InvertedBoolConverter";
		bindingExtension49.Converter = communityToolkitValueConverter;
		bindingExtension49.Path = "CurrentAccount.IsLoaded";
		bindingExtension49.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension49.TypedBinding.Mode = bindingExtension49.Mode;
		bindingExtension49.TypedBinding.Converter = bindingExtension49.Converter;
		bindingExtension49.TypedBinding.ConverterParameter = bindingExtension49.ConverterParameter;
		bindingExtension49.TypedBinding.StringFormat = bindingExtension49.StringFormat;
		bindingExtension49.TypedBinding.Source = bindingExtension49.Source;
		bindingExtension49.TypedBinding.UpdateSourceEventName = bindingExtension49.UpdateSourceEventName;
		bindingExtension49.TypedBinding.FallbackValue = bindingExtension49.FallbackValue;
		bindingExtension49.TypedBinding.TargetNullValue = bindingExtension49.TargetNullValue;
		BindingBase typedBinding49 = bindingExtension49.TypedBinding;
		grid5.SetBinding(VisualElement.IsVisibleProperty, typedBinding49);
		grid5.SetValue(Grid.RowProperty, 8);
		grid5.SetValue(Grid.ColumnProperty, 2);
		grid5.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 18.0, 0.0));
		grid5.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid5.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid5.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid5.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		grid5.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		staticResourceExtension16.Key = "InvertedBoolConverter";
		bindingExtension50.Converter = communityToolkitValueConverter;
		bindingExtension50.Path = "CurrentAccount.IsLoaded";
		bindingExtension50.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension50.TypedBinding.Mode = bindingExtension50.Mode;
		bindingExtension50.TypedBinding.Converter = bindingExtension50.Converter;
		bindingExtension50.TypedBinding.ConverterParameter = bindingExtension50.ConverterParameter;
		bindingExtension50.TypedBinding.StringFormat = bindingExtension50.StringFormat;
		bindingExtension50.TypedBinding.Source = bindingExtension50.Source;
		bindingExtension50.TypedBinding.UpdateSourceEventName = bindingExtension50.UpdateSourceEventName;
		bindingExtension50.TypedBinding.FallbackValue = bindingExtension50.FallbackValue;
		bindingExtension50.TypedBinding.TargetNullValue = bindingExtension50.TargetNullValue;
		BindingBase typedBinding50 = bindingExtension50.TypedBinding;
		activityIndicator5.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding50);
		grid5.Children.Add(activityIndicator5);
		grid8.Children.Add(grid5);
		boxView5.SetValue(Grid.RowProperty, 9);
		boxView5.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension26.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider34 = new XamlServiceProvider();
		xamlServiceProvider34.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(360, 46)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider34);
		((IDynamicResourceHandler)boxView5).SetDynamicResource(VisualElement.StyleProperty, dynamicResource26.Key);
		boxView5.SetValue(View.MarginProperty, new Thickness(0.0));
		grid8.Children.Add(boxView5);
		label15.SetValue(Grid.RowProperty, 10);
		label15.SetValue(Grid.ColumnProperty, 0);
		label15.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label15.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension27.Key = "LBTNA";
		XamlServiceProvider xamlServiceProvider35 = new XamlServiceProvider();
		xamlServiceProvider35.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(367, 44)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider35);
		((IDynamicResourceHandler)label15).SetDynamicResource(Label.TextProperty, dynamicResource27.Key);
		label15.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		dynamicResourceExtension28.Key = "Default60";
		XamlServiceProvider xamlServiceProvider36 = new XamlServiceProvider();
		xamlServiceProvider36.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(369, 44)));
		DynamicResource dynamicResource28 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider36);
		((IDynamicResourceHandler)label15).SetDynamicResource(Label.TextColorProperty, dynamicResource28.Key);
		label15.SetValue(Label.FontSizeProperty, 16.0);
		label15.SetValue(Element.AutomationIdProperty, "LblAccount-Home");
		grid8.Children.Add(label15);
		grid6.SetValue(Grid.RowProperty, 10);
		grid6.SetValue(Grid.ColumnProperty, 1);
		grid6.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		bindingExtension51.Path = "CurrentAccount.IsLoaded";
		bindingExtension51.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension51.TypedBinding.Mode = bindingExtension51.Mode;
		bindingExtension51.TypedBinding.Converter = bindingExtension51.Converter;
		bindingExtension51.TypedBinding.ConverterParameter = bindingExtension51.ConverterParameter;
		bindingExtension51.TypedBinding.StringFormat = bindingExtension51.StringFormat;
		bindingExtension51.TypedBinding.Source = bindingExtension51.Source;
		bindingExtension51.TypedBinding.UpdateSourceEventName = bindingExtension51.UpdateSourceEventName;
		bindingExtension51.TypedBinding.FallbackValue = bindingExtension51.FallbackValue;
		bindingExtension51.TypedBinding.TargetNullValue = bindingExtension51.TargetNullValue;
		BindingBase typedBinding51 = bindingExtension51.TypedBinding;
		grid6.SetBinding(VisualElement.IsVisibleProperty, typedBinding51);
		bindingExtension52.Path = "CopyAccountNumberCommand";
		bindingExtension52.TypedBinding = new TypedBinding<HomePageViewModel, IAsyncRelayCommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.CopyAccountNumberCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CopyAccountNumberCommand")
		});
		bindingExtension52.TypedBinding.Mode = bindingExtension52.Mode;
		bindingExtension52.TypedBinding.Converter = bindingExtension52.Converter;
		bindingExtension52.TypedBinding.ConverterParameter = bindingExtension52.ConverterParameter;
		bindingExtension52.TypedBinding.StringFormat = bindingExtension52.StringFormat;
		bindingExtension52.TypedBinding.Source = bindingExtension52.Source;
		bindingExtension52.TypedBinding.UpdateSourceEventName = bindingExtension52.UpdateSourceEventName;
		bindingExtension52.TypedBinding.FallbackValue = bindingExtension52.FallbackValue;
		bindingExtension52.TypedBinding.TargetNullValue = bindingExtension52.TargetNullValue;
		BindingBase typedBinding52 = bindingExtension52.TypedBinding;
		tapGestureRecognizer3.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding52);
		grid6.GestureRecognizers.Add(tapGestureRecognizer3);
		label16.SetValue(Grid.ColumnProperty, 0);
		label16.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label16.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension53.Path = "CurrentAccount.AccountNumber";
		bindingExtension53.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).AccountNumber, true);
				}
			}
			return ((string, bool))default;
		}, (HomePageViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).AccountNumber = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "AccountNumber")
		});
		bindingExtension53.TypedBinding.Mode = bindingExtension53.Mode;
		bindingExtension53.TypedBinding.Converter = bindingExtension53.Converter;
		bindingExtension53.TypedBinding.ConverterParameter = bindingExtension53.ConverterParameter;
		bindingExtension53.TypedBinding.StringFormat = bindingExtension53.StringFormat;
		bindingExtension53.TypedBinding.Source = bindingExtension53.Source;
		bindingExtension53.TypedBinding.UpdateSourceEventName = bindingExtension53.UpdateSourceEventName;
		bindingExtension53.TypedBinding.FallbackValue = bindingExtension53.FallbackValue;
		bindingExtension53.TypedBinding.TargetNullValue = bindingExtension53.TargetNullValue;
		BindingBase typedBinding53 = bindingExtension53.TypedBinding;
		label16.SetBinding(Label.TextProperty, typedBinding53);
		label16.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label16.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label16.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension29.Key = "Default60";
		XamlServiceProvider xamlServiceProvider37 = new XamlServiceProvider();
		xamlServiceProvider37.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(386, 45)));
		DynamicResource dynamicResource29 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension29).ProvideValue((IServiceProvider)xamlServiceProvider37);
		((IDynamicResourceHandler)label16).SetDynamicResource(Label.TextColorProperty, dynamicResource29.Key);
		label16.SetValue(Label.FontSizeProperty, 16.0);
		label16.SetValue(Element.AutomationIdProperty, "LblAccountValue-home");
		grid6.Children.Add(label16);
		label17.SetValue(Grid.ColumnProperty, 1);
		label17.SetValue(View.MarginProperty, new Thickness(5.0, 0.0, 0.0, 0.0));
		label17.SetValue(Label.TextProperty, value5);
		label17.SetValue(Label.FontFamilyProperty, "FASolid");
		dynamicResourceExtension30.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider38 = new XamlServiceProvider();
		xamlServiceProvider38.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(394, 45)));
		DynamicResource dynamicResource30 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension30).ProvideValue((IServiceProvider)xamlServiceProvider38);
		((IDynamicResourceHandler)label17).SetDynamicResource(Label.TextColorProperty, dynamicResource30.Key);
		label17.SetValue(Label.FontSizeProperty, 16.0);
		label17.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid6.Children.Add(label17);
		grid8.Children.Add(grid6);
		staticResourceExtension17.Key = "InvertedBoolConverter";
		bindingExtension54.Converter = communityToolkitValueConverter;
		bindingExtension54.Path = "CurrentAccount.IsLoaded";
		bindingExtension54.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension54.TypedBinding.Mode = bindingExtension54.Mode;
		bindingExtension54.TypedBinding.Converter = bindingExtension54.Converter;
		bindingExtension54.TypedBinding.ConverterParameter = bindingExtension54.ConverterParameter;
		bindingExtension54.TypedBinding.StringFormat = bindingExtension54.StringFormat;
		bindingExtension54.TypedBinding.Source = bindingExtension54.Source;
		bindingExtension54.TypedBinding.UpdateSourceEventName = bindingExtension54.UpdateSourceEventName;
		bindingExtension54.TypedBinding.FallbackValue = bindingExtension54.FallbackValue;
		bindingExtension54.TypedBinding.TargetNullValue = bindingExtension54.TargetNullValue;
		BindingBase typedBinding54 = bindingExtension54.TypedBinding;
		grid7.SetBinding(VisualElement.IsVisibleProperty, typedBinding54);
		grid7.SetValue(Grid.RowProperty, 10);
		grid7.SetValue(Grid.ColumnProperty, 1);
		grid7.SetValue(VisualElement.HeightRequestProperty, 25.0);
		grid7.SetValue(VisualElement.WidthRequestProperty, 25.0);
		grid7.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 18.0, 0.0));
		grid7.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		grid7.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		staticResourceExtension18.Key = "InvertedBoolConverter";
		bindingExtension55.Converter = communityToolkitValueConverter;
		bindingExtension55.Path = "CurrentAccount.IsLoaded";
		bindingExtension55.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension55.TypedBinding.Mode = bindingExtension55.Mode;
		bindingExtension55.TypedBinding.Converter = bindingExtension55.Converter;
		bindingExtension55.TypedBinding.ConverterParameter = bindingExtension55.ConverterParameter;
		bindingExtension55.TypedBinding.StringFormat = bindingExtension55.StringFormat;
		bindingExtension55.TypedBinding.Source = bindingExtension55.Source;
		bindingExtension55.TypedBinding.UpdateSourceEventName = bindingExtension55.UpdateSourceEventName;
		bindingExtension55.TypedBinding.FallbackValue = bindingExtension55.FallbackValue;
		bindingExtension55.TypedBinding.TargetNullValue = bindingExtension55.TargetNullValue;
		BindingBase typedBinding55 = bindingExtension55.TypedBinding;
		activityIndicator6.SetBinding(ActivityIndicator.IsRunningProperty, typedBinding55);
		grid7.Children.Add(activityIndicator6);
		grid8.Children.Add(grid7);
		boxView6.SetValue(Grid.RowProperty, 11);
		boxView6.SetValue(Grid.ColumnSpanProperty, 2);
		boxView6.SetValue(View.MarginProperty, new Thickness(0.0));
		dynamicResourceExtension31.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider39 = new XamlServiceProvider();
		xamlServiceProvider39.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(416, 46)));
		DynamicResource dynamicResource31 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension31).ProvideValue((IServiceProvider)xamlServiceProvider39);
		((IDynamicResourceHandler)boxView6).SetDynamicResource(VisualElement.StyleProperty, dynamicResource31.Key);
		grid8.Children.Add(boxView6);
		stackLayout2.Children.Add(grid8);
		grid9.Children.Add(stackLayout2);
		stackLayout3.SetValue(Grid.RowProperty, 1);
		stackLayout3.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		actionList.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		bindingExtension56.Path = "ItemSource";
		bindingExtension56.TypedBinding = new TypedBinding<HomePageViewModel, IEnumerable<ActionItem>>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.ItemSource, true) : default((IEnumerable<ActionItem>, bool)), (HomePageViewModel P_0, IEnumerable<ActionItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ItemSource = P_1;
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "ItemSource")
		});
		bindingExtension56.TypedBinding.Mode = bindingExtension56.Mode;
		bindingExtension56.TypedBinding.Converter = bindingExtension56.Converter;
		bindingExtension56.TypedBinding.ConverterParameter = bindingExtension56.ConverterParameter;
		bindingExtension56.TypedBinding.StringFormat = bindingExtension56.StringFormat;
		bindingExtension56.TypedBinding.Source = bindingExtension56.Source;
		bindingExtension56.TypedBinding.UpdateSourceEventName = bindingExtension56.UpdateSourceEventName;
		bindingExtension56.TypedBinding.FallbackValue = bindingExtension56.FallbackValue;
		bindingExtension56.TypedBinding.TargetNullValue = bindingExtension56.TargetNullValue;
		BindingBase typedBinding56 = bindingExtension56.TypedBinding;
		actionList.SetBinding(ActionList.ItemSourceProperty, typedBinding56);
		stackLayout3.Children.Add(actionList);
		grid9.Children.Add(stackLayout3);
		stackLayout4.SetValue(Grid.RowProperty, 2);
		stackLayout4.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout4.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		bindingExtension57.Path = "VisibleMovements";
		bindingExtension57.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.VisibleMovements, true) : default((bool, bool)), (HomePageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.VisibleMovements = P_1;
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "VisibleMovements")
		});
		bindingExtension57.TypedBinding.Mode = bindingExtension57.Mode;
		bindingExtension57.TypedBinding.Converter = bindingExtension57.Converter;
		bindingExtension57.TypedBinding.ConverterParameter = bindingExtension57.ConverterParameter;
		bindingExtension57.TypedBinding.StringFormat = bindingExtension57.StringFormat;
		bindingExtension57.TypedBinding.Source = bindingExtension57.Source;
		bindingExtension57.TypedBinding.UpdateSourceEventName = bindingExtension57.UpdateSourceEventName;
		bindingExtension57.TypedBinding.FallbackValue = bindingExtension57.FallbackValue;
		bindingExtension57.TypedBinding.TargetNullValue = bindingExtension57.TargetNullValue;
		BindingBase typedBinding57 = bindingExtension57.TypedBinding;
		button.SetBinding(VisualElement.IsVisibleProperty, typedBinding57);
		bindingExtension58.Path = "CurrentAccount.IsLoaded";
		bindingExtension58.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension58.TypedBinding.Mode = bindingExtension58.Mode;
		bindingExtension58.TypedBinding.Converter = bindingExtension58.Converter;
		bindingExtension58.TypedBinding.ConverterParameter = bindingExtension58.ConverterParameter;
		bindingExtension58.TypedBinding.StringFormat = bindingExtension58.StringFormat;
		bindingExtension58.TypedBinding.Source = bindingExtension58.Source;
		bindingExtension58.TypedBinding.UpdateSourceEventName = bindingExtension58.UpdateSourceEventName;
		bindingExtension58.TypedBinding.FallbackValue = bindingExtension58.FallbackValue;
		bindingExtension58.TypedBinding.TargetNullValue = bindingExtension58.TargetNullValue;
		BindingBase typedBinding58 = bindingExtension58.TypedBinding;
		button.SetBinding(VisualElement.IsEnabledProperty, typedBinding58);
		dynamicResourceExtension32.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider40 = new XamlServiceProvider();
		xamlServiceProvider40.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(435, 37)));
		DynamicResource dynamicResource32 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension32).ProvideValue((IServiceProvider)xamlServiceProvider40);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource32.Key);
		dynamicResourceExtension33.Key = "BNTVM";
		XamlServiceProvider xamlServiceProvider41 = new XamlServiceProvider();
		xamlServiceProvider41.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(436, 37)));
		DynamicResource dynamicResource33 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension33).ProvideValue((IServiceProvider)xamlServiceProvider41);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource33.Key);
		bindingExtension59.Path = "MovementsCommand";
		bindingExtension59.TypedBinding = new TypedBinding<HomePageViewModel, ICommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.MovementsCommand, true) : default((ICommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "MovementsCommand")
		});
		bindingExtension59.TypedBinding.Mode = bindingExtension59.Mode;
		bindingExtension59.TypedBinding.Converter = bindingExtension59.Converter;
		bindingExtension59.TypedBinding.ConverterParameter = bindingExtension59.ConverterParameter;
		bindingExtension59.TypedBinding.StringFormat = bindingExtension59.StringFormat;
		bindingExtension59.TypedBinding.Source = bindingExtension59.Source;
		bindingExtension59.TypedBinding.UpdateSourceEventName = bindingExtension59.UpdateSourceEventName;
		bindingExtension59.TypedBinding.FallbackValue = bindingExtension59.FallbackValue;
		bindingExtension59.TypedBinding.TargetNullValue = bindingExtension59.TargetNullValue;
		BindingBase typedBinding59 = bindingExtension59.TypedBinding;
		button.SetBinding(Button.CommandProperty, typedBinding59);
		button.SetValue(Element.AutomationIdProperty, "BtnMovements-Home");
		stackLayout4.Children.Add(button);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		bindingExtension60.Path = "CurrentAccount.HasActivePockets";
		bindingExtension60.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).HasActivePockets, true);
				}
			}
			return ((bool, bool))default;
		}, null, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "HasActivePockets")
		});
		bindingExtension60.TypedBinding.Mode = bindingExtension60.Mode;
		bindingExtension60.TypedBinding.Converter = bindingExtension60.Converter;
		bindingExtension60.TypedBinding.ConverterParameter = bindingExtension60.ConverterParameter;
		bindingExtension60.TypedBinding.StringFormat = bindingExtension60.StringFormat;
		bindingExtension60.TypedBinding.Source = bindingExtension60.Source;
		bindingExtension60.TypedBinding.UpdateSourceEventName = bindingExtension60.UpdateSourceEventName;
		bindingExtension60.TypedBinding.FallbackValue = bindingExtension60.FallbackValue;
		bindingExtension60.TypedBinding.TargetNullValue = bindingExtension60.TargetNullValue;
		BindingBase typedBinding60 = bindingExtension60.TypedBinding;
		button2.SetBinding(VisualElement.IsVisibleProperty, typedBinding60);
		bindingExtension61.Path = "CurrentAccount.IsLoaded";
		bindingExtension61.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension61.TypedBinding.Mode = bindingExtension61.Mode;
		bindingExtension61.TypedBinding.Converter = bindingExtension61.Converter;
		bindingExtension61.TypedBinding.ConverterParameter = bindingExtension61.ConverterParameter;
		bindingExtension61.TypedBinding.StringFormat = bindingExtension61.StringFormat;
		bindingExtension61.TypedBinding.Source = bindingExtension61.Source;
		bindingExtension61.TypedBinding.UpdateSourceEventName = bindingExtension61.UpdateSourceEventName;
		bindingExtension61.TypedBinding.FallbackValue = bindingExtension61.FallbackValue;
		bindingExtension61.TypedBinding.TargetNullValue = bindingExtension61.TargetNullValue;
		BindingBase typedBinding61 = bindingExtension61.TypedBinding;
		button2.SetBinding(VisualElement.IsEnabledProperty, typedBinding61);
		dynamicResourceExtension34.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider42 = new XamlServiceProvider();
		xamlServiceProvider42.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(445, 37)));
		DynamicResource dynamicResource34 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension34).ProvideValue((IServiceProvider)xamlServiceProvider42);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource34.Key);
		dynamicResourceExtension35.Key = "BNTMM";
		XamlServiceProvider xamlServiceProvider43 = new XamlServiceProvider();
		xamlServiceProvider43.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(446, 37)));
		DynamicResource dynamicResource35 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension35).ProvideValue((IServiceProvider)xamlServiceProvider43);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource35.Key);
		bindingExtension62.Path = "PocketsCommand";
		bindingExtension62.TypedBinding = new TypedBinding<HomePageViewModel, ICommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.PocketsCommand, true) : default((ICommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "PocketsCommand")
		});
		bindingExtension62.TypedBinding.Mode = bindingExtension62.Mode;
		bindingExtension62.TypedBinding.Converter = bindingExtension62.Converter;
		bindingExtension62.TypedBinding.ConverterParameter = bindingExtension62.ConverterParameter;
		bindingExtension62.TypedBinding.StringFormat = bindingExtension62.StringFormat;
		bindingExtension62.TypedBinding.Source = bindingExtension62.Source;
		bindingExtension62.TypedBinding.UpdateSourceEventName = bindingExtension62.UpdateSourceEventName;
		bindingExtension62.TypedBinding.FallbackValue = bindingExtension62.FallbackValue;
		bindingExtension62.TypedBinding.TargetNullValue = bindingExtension62.TargetNullValue;
		BindingBase typedBinding62 = bindingExtension62.TypedBinding;
		button2.SetBinding(Button.CommandProperty, typedBinding62);
		button2.SetValue(Element.AutomationIdProperty, "BtnPockets-Home");
		stackLayout4.Children.Add(button2);
		button3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		bindingExtension63.Path = "CurrentAccount.IsLoaded";
		bindingExtension63.TypedBinding = new TypedBinding<HomePageViewModel, bool>((HomePageViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					return (((Account)obj).IsLoaded, true);
				}
			}
			return ((bool, bool))default;
		}, (HomePageViewModel P_0, bool P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((BaseViewModel)obj).CurrentAccount;
				if (obj != null)
				{
					((Account)obj).IsLoaded = P_1;
				}
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[2]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "CurrentAccount"),
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0.CurrentAccount, "IsLoaded")
		});
		bindingExtension63.TypedBinding.Mode = bindingExtension63.Mode;
		bindingExtension63.TypedBinding.Converter = bindingExtension63.Converter;
		bindingExtension63.TypedBinding.ConverterParameter = bindingExtension63.ConverterParameter;
		bindingExtension63.TypedBinding.StringFormat = bindingExtension63.StringFormat;
		bindingExtension63.TypedBinding.Source = bindingExtension63.Source;
		bindingExtension63.TypedBinding.UpdateSourceEventName = bindingExtension63.UpdateSourceEventName;
		bindingExtension63.TypedBinding.FallbackValue = bindingExtension63.FallbackValue;
		bindingExtension63.TypedBinding.TargetNullValue = bindingExtension63.TargetNullValue;
		BindingBase typedBinding63 = bindingExtension63.TypedBinding;
		button3.SetBinding(VisualElement.IsEnabledProperty, typedBinding63);
		dynamicResourceExtension36.Key = "LBTCD";
		XamlServiceProvider xamlServiceProvider44 = new XamlServiceProvider();
		xamlServiceProvider44.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(454, 37)));
		DynamicResource dynamicResource36 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension36).ProvideValue((IServiceProvider)xamlServiceProvider44);
		((IDynamicResourceHandler)button3).SetDynamicResource(Button.TextProperty, dynamicResource36.Key);
		bindingExtension64.Path = "AccountDetailCommand";
		bindingExtension64.TypedBinding = new TypedBinding<HomePageViewModel, ICommand>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.AccountDetailCommand, true) : default((ICommand, bool)), null, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "AccountDetailCommand")
		});
		bindingExtension64.TypedBinding.Mode = bindingExtension64.Mode;
		bindingExtension64.TypedBinding.Converter = bindingExtension64.Converter;
		bindingExtension64.TypedBinding.ConverterParameter = bindingExtension64.ConverterParameter;
		bindingExtension64.TypedBinding.StringFormat = bindingExtension64.StringFormat;
		bindingExtension64.TypedBinding.Source = bindingExtension64.Source;
		bindingExtension64.TypedBinding.UpdateSourceEventName = bindingExtension64.UpdateSourceEventName;
		bindingExtension64.TypedBinding.FallbackValue = bindingExtension64.FallbackValue;
		bindingExtension64.TypedBinding.TargetNullValue = bindingExtension64.TargetNullValue;
		BindingBase typedBinding64 = bindingExtension64.TypedBinding;
		button3.SetBinding(Button.CommandProperty, typedBinding64);
		button3.SetValue(Element.AutomationIdProperty, "BtnCardDetail-Home");
		bindingExtension65.Path = "NameStyle";
		bindingExtension65.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.NameStyle, true) : default((string, bool)), (HomePageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.NameStyle = P_1;
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "NameStyle")
		});
		bindingExtension65.TypedBinding.Mode = bindingExtension65.Mode;
		bindingExtension65.TypedBinding.Converter = bindingExtension65.Converter;
		bindingExtension65.TypedBinding.ConverterParameter = bindingExtension65.ConverterParameter;
		bindingExtension65.TypedBinding.StringFormat = bindingExtension65.StringFormat;
		bindingExtension65.TypedBinding.Source = bindingExtension65.Source;
		bindingExtension65.TypedBinding.UpdateSourceEventName = bindingExtension65.UpdateSourceEventName;
		bindingExtension65.TypedBinding.FallbackValue = bindingExtension65.FallbackValue;
		bindingExtension65.TypedBinding.TargetNullValue = bindingExtension65.TargetNullValue;
		BindingBase typedBinding65 = bindingExtension65.TypedBinding;
		dataTrigger.Binding = typedBinding65;
		dataTrigger.Value = "Tengo";
		setter.Property = VisualElement.StyleProperty;
		dynamicResourceExtension37.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider45 = new XamlServiceProvider();
		xamlServiceProvider45.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(461, 77)));
		DynamicResource value6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension37).ProvideValue((IServiceProvider)xamlServiceProvider45);
		setter.Value = value6;
		dataTrigger.Setters.Add(setter);
		style.Triggers.Add(dataTrigger);
		bindingExtension66.Path = "NameStyle";
		bindingExtension66.TypedBinding = new TypedBinding<HomePageViewModel, string>((HomePageViewModel P_0) => (P_0 != null) ? (P_0.NameStyle, true) : default((string, bool)), (HomePageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.NameStyle = P_1;
			}
		}, new Tuple<Func<HomePageViewModel, object>, string>[1]
		{
			new Tuple<Func<HomePageViewModel, object>, string>((HomePageViewModel P_0) => P_0, "NameStyle")
		});
		bindingExtension66.TypedBinding.Mode = bindingExtension66.Mode;
		bindingExtension66.TypedBinding.Converter = bindingExtension66.Converter;
		bindingExtension66.TypedBinding.ConverterParameter = bindingExtension66.ConverterParameter;
		bindingExtension66.TypedBinding.StringFormat = bindingExtension66.StringFormat;
		bindingExtension66.TypedBinding.Source = bindingExtension66.Source;
		bindingExtension66.TypedBinding.UpdateSourceEventName = bindingExtension66.UpdateSourceEventName;
		bindingExtension66.TypedBinding.FallbackValue = bindingExtension66.FallbackValue;
		bindingExtension66.TypedBinding.TargetNullValue = bindingExtension66.TargetNullValue;
		BindingBase typedBinding66 = bindingExtension66.TypedBinding;
		dataTrigger2.Binding = typedBinding66;
		dataTrigger2.Value = "Colibri";
		setter2.Property = VisualElement.StyleProperty;
		dynamicResourceExtension38.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider46 = new XamlServiceProvider();
		xamlServiceProvider46.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(464, 77)));
		DynamicResource value7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension38).ProvideValue((IServiceProvider)xamlServiceProvider46);
		setter2.Value = value7;
		dataTrigger2.Setters.Add(setter2);
		style.Triggers.Add(dataTrigger2);
		button3.SetValue(VisualElement.StyleProperty, style);
		stackLayout4.Children.Add(button3);
		grid9.Children.Add(stackLayout4);
		border.SetValue(Border.ContentProperty, grid9);
		grid10.Children.Add(border);
		scrollView.Content = grid10;
		grid11.Children.Add(scrollView);
		refreshView.SetValue(ContentView.ContentProperty, grid11);
		homePage.SetValue(ContentPage.ContentProperty, refreshView);
	}
}
