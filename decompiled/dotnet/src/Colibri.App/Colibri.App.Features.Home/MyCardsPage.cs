using System;
using System.CodeDom.Compiler;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Windows.Input;
using Colibri.App.Controls.Image;
using Colibri.App.Data;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.App.ViewModels.Home;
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

[XamlFilePath("Features/Home/MyCardsPage.xaml")]
public class MyCardsPage : ContentPage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private ContentPage MyCards;

	public MyCardsPage(LocalDbService localDB, IAccountLogicService accountLogicServices)
	{
		InitializeComponent();
		ConfigurePage();
		BindingContext = new MyCardsPageViewModel(localDB, accountLogicServices, Navigation);
	}

	private void ConfigurePage()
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

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("MyCards")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		BindingExtension bindingExtension = new BindingExtension();
		DataTemplate dataTemplate = new DataTemplate();
		CollectionView collectionView = new CollectionView();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		Button button = new Button();
		StackLayout stackLayout = new StackLayout();
		Grid grid = new Grid();
		Border border = new Border();
		ScrollView scrollView = new ScrollView();
		Grid grid2 = new Grid();
		MyCardsPage myCardsPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(myCardsPage = this) ?? new NameScope());
		NameScope.SetNameScope(myCardsPage, nameScope);
		((INameScope)nameScope).RegisterName("MyCards", (object)myCardsPage);
		if (myCardsPage.StyleId == null)
		{
			myCardsPage.StyleId = "MyCards";
		}
		grid2.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		collectionView.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		MyCards = myCardsPage;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)myCardsPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(16, 25)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource2.Key);
		border.SetValue(View.MarginProperty, new Thickness(18.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		label.SetValue(Grid.RowProperty, 0);
		label.SetValue(Label.TextProperty, "Mis Tarjetas");
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension3.Key = "Default80";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 33)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Element.AutomationIdProperty, "LblMyCards-MyCards");
		grid.Children.Add(label);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		dynamicResourceExtension4.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(33, 33)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource4.Key);
		grid.Children.Add(boxView);
		collectionView.SetValue(Grid.RowProperty, 2);
		collectionView.SetValue(SelectableItemsView.SelectionModeProperty, SelectionMode.None);
		collectionView.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		bindingExtension.Path = "Accounts";
		bindingExtension.TypedBinding = new TypedBinding<MyCardsPageViewModel, ObservableCollection<Account>>((MyCardsPageViewModel P_0) => (P_0 != null) ? (P_0.Accounts, true) : default((ObservableCollection<Account>, bool)), (MyCardsPageViewModel P_0, ObservableCollection<Account> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Accounts = P_1;
			}
		}, new Tuple<Func<MyCardsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyCardsPageViewModel, object>, string>((MyCardsPageViewModel P_0) => P_0, "Accounts")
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
		collectionView.SetBinding(ItemsView.ItemsSourceProperty, typedBinding);
		collectionView.SetValue(ItemsView.VerticalScrollBarVisibilityProperty, ScrollBarVisibility.Never);
		NameScope _scope0 = nameScope;
		NameScope _scope1 = nameScope;
		NameScope _scope2 = nameScope;
		NameScope _scope3 = nameScope;
		NameScope _scope4 = nameScope;
		NameScope _scope5 = nameScope;
		NameScope _scope6 = nameScope;
		NameScope _scope7 = nameScope;
		NameScope _scope8 = nameScope;
		NameScope _scope9 = nameScope;
		NameScope _scope10 = nameScope;
		NameScope _scope11 = nameScope;
		NameScope _scope12 = nameScope;
		NameScope _scope13 = nameScope;
		NameScope _scope14 = nameScope;
		NameScope _scope15 = nameScope;
		NameScope _scope16 = nameScope;
		NameScope _scope17 = nameScope;
		NameScope _scope18 = nameScope;
		NameScope _scope19 = nameScope;
		NameScope _scope20 = nameScope;
		NameScope _scope21 = nameScope;
		NameScope _scope22 = nameScope;
		NameScope _scope23 = nameScope;
		NameScope _scope24 = nameScope;
		NameScope _scope25 = nameScope;
		NameScope _scope26 = nameScope;
		NameScope _scope27 = nameScope;
		NameScope _scope28 = nameScope;
		NameScope _scope29 = nameScope;
		NameScope _scope30 = nameScope;
		NameScope _scope31 = nameScope;
		NameScope _scope32 = nameScope;
		NameScope _scope33 = nameScope;
		NameScope _scope34 = nameScope;
		NameScope _scope35 = nameScope;
		NameScope _scope36 = nameScope;
		NameScope _scope37 = nameScope;
		NameScope _scope38 = nameScope;
		NameScope _scope39 = nameScope;
		NameScope _scope40 = nameScope;
		NameScope _scope41 = nameScope;
		NameScope _scope42 = nameScope;
		NameScope _scope43 = nameScope;
		NameScope _scope44 = nameScope;
		NameScope _scope45 = nameScope;
		NameScope _scope46 = nameScope;
		NameScope _scope47 = nameScope;
		NameScope _scope48 = nameScope;
		NameScope _scope49 = nameScope;
		NameScope _scope50 = nameScope;
		NameScope _scope51 = nameScope;
		NameScope _scope52 = nameScope;
		NameScope _scope53 = nameScope;
		NameScope _scope54 = nameScope;
		NameScope _scope55 = nameScope;
		object[] array = new object[0 + 7];
		array[0] = dataTemplate;
		array[1] = collectionView;
		array[2] = grid;
		array[3] = border;
		array[4] = scrollView;
		array[5] = grid2;
		array[6] = myCardsPage;
		object[] parentValues = array;
		MyCardsPage root = myCardsPage;
		dataTemplate.LoadTemplate = () =>
		{
			NameScope nameScope2 = _scope0;
			NameScope nameScope3 = _scope1;
			NameScope nameScope4 = _scope2;
			NameScope nameScope5 = _scope3;
			NameScope nameScope6 = _scope4;
			NameScope nameScope7 = _scope5;
			NameScope nameScope8 = _scope6;
			NameScope nameScope9 = _scope7;
			NameScope nameScope10 = _scope8;
			NameScope nameScope11 = _scope9;
			NameScope nameScope12 = _scope10;
			NameScope nameScope13 = _scope11;
			NameScope nameScope14 = _scope12;
			NameScope nameScope15 = _scope13;
			NameScope nameScope16 = _scope14;
			NameScope nameScope17 = _scope15;
			NameScope nameScope18 = _scope16;
			NameScope nameScope19 = _scope17;
			NameScope nameScope20 = _scope18;
			NameScope nameScope21 = _scope19;
			NameScope nameScope22 = _scope20;
			NameScope nameScope23 = _scope21;
			NameScope nameScope24 = _scope22;
			NameScope nameScope25 = _scope23;
			NameScope nameScope26 = _scope24;
			NameScope nameScope27 = _scope25;
			NameScope nameScope28 = _scope26;
			NameScope nameScope29 = _scope27;
			NameScope nameScope30 = _scope28;
			NameScope nameScope31 = _scope29;
			NameScope nameScope32 = _scope30;
			NameScope nameScope33 = _scope31;
			NameScope nameScope34 = _scope32;
			NameScope nameScope35 = _scope33;
			NameScope nameScope36 = _scope34;
			NameScope nameScope37 = _scope35;
			NameScope nameScope38 = _scope36;
			NameScope nameScope39 = _scope37;
			NameScope nameScope40 = _scope38;
			NameScope nameScope41 = _scope39;
			NameScope nameScope42 = _scope40;
			NameScope nameScope43 = _scope41;
			NameScope nameScope44 = _scope42;
			NameScope nameScope45 = _scope43;
			NameScope nameScope46 = _scope44;
			NameScope nameScope47 = _scope45;
			NameScope nameScope48 = _scope46;
			NameScope nameScope49 = _scope47;
			NameScope nameScope50 = _scope48;
			NameScope nameScope51 = _scope49;
			NameScope nameScope52 = _scope50;
			NameScope nameScope53 = _scope51;
			NameScope nameScope54 = _scope52;
			NameScope nameScope55 = _scope53;
			NameScope nameScope56 = _scope54;
			NameScope nameScope57 = _scope55;
			BindingExtension bindingExtension4 = new BindingExtension();
			BindingExtension bindingExtension5 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			BindingExtension bindingExtension6 = new BindingExtension();
			CustomCachedImage customCachedImage = new CustomCachedImage();
			BindingExtension bindingExtension7 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
			Label label2 = new Label();
			BindingExtension bindingExtension8 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
			Label label3 = new Label();
			DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
			BoxView boxView2 = new BoxView();
			Grid grid3 = new Grid();
			NameScope value = new NameScope();
			NameScope.SetNameScope(grid3, value);
			tapGestureRecognizer.transientNamescope = value;
			customCachedImage.transientNamescope = value;
			label2.transientNamescope = value;
			label3.transientNamescope = value;
			boxView2.transientNamescope = value;
			grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
			grid3.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
			grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
			grid3.SetValue(View.MarginProperty, new Thickness(0.0));
			tapGestureRecognizer.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
			bindingExtension4.Path = "SelectedAccountCommand";
			bindingExtension4.TypedBinding = new TypedBinding<Account, ICommand>((Account P_0) => (P_0 != null) ? (P_0.SelectedAccountCommand, true) : default((ICommand, bool)), (Account P_0, ICommand P_1) =>
			{
				if (P_0 != null)
				{
					P_0.SelectedAccountCommand = P_1;
				}
			}, new Tuple<Func<Account, object>, string>[1]
			{
				new Tuple<Func<Account, object>, string>((Account P_0) => P_0, "SelectedAccountCommand")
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
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding4);
			bindingExtension5.Path = ".";
			bindingExtension5.TypedBinding = new TypedBinding<Account, Account>((Account P_0) => (P_0, true), null, null);
			bindingExtension5.TypedBinding.Mode = bindingExtension5.Mode;
			bindingExtension5.TypedBinding.Converter = bindingExtension5.Converter;
			bindingExtension5.TypedBinding.ConverterParameter = bindingExtension5.ConverterParameter;
			bindingExtension5.TypedBinding.StringFormat = bindingExtension5.StringFormat;
			bindingExtension5.TypedBinding.Source = bindingExtension5.Source;
			bindingExtension5.TypedBinding.UpdateSourceEventName = bindingExtension5.UpdateSourceEventName;
			bindingExtension5.TypedBinding.FallbackValue = bindingExtension5.FallbackValue;
			bindingExtension5.TypedBinding.TargetNullValue = bindingExtension5.TargetNullValue;
			BindingBase typedBinding5 = bindingExtension5.TypedBinding;
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding5);
			grid3.GestureRecognizers.Add(tapGestureRecognizer);
			customCachedImage.SetValue(Grid.RowSpanProperty, 2);
			customCachedImage.SetValue(View.MarginProperty, new Thickness(0.0, 15.0, 0.0, 0.0));
			bindingExtension6.Path = "ImageProductSmall";
			bindingExtension6.TypedBinding = new TypedBinding<Account, string>((Account P_0) => (P_0 != null) ? (P_0.ImageProductSmall, true) : default((string, bool)), (Account P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.ImageProductSmall = P_1;
				}
			}, new Tuple<Func<Account, object>, string>[1]
			{
				new Tuple<Func<Account, object>, string>((Account P_0) => P_0, "ImageProductSmall")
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
			customCachedImage.SetBinding(CachedImage.SourceProperty, typedBinding6);
			customCachedImage.SetValue(VisualElement.HeightRequestProperty, 48.0);
			customCachedImage.SetValue(VisualElement.MaximumWidthRequestProperty, 64.0);
			customCachedImage.SetValue(CachedImage.ErrorPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
			customCachedImage.SetValue(CachedImage.LoadingPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
			grid3.Children.Add(customCachedImage);
			label2.SetValue(Grid.ColumnProperty, 1);
			bindingExtension7.Path = "Alias";
			bindingExtension7.TypedBinding = new TypedBinding<Account, string>((Account P_0) => (P_0 != null) ? (P_0.Alias, true) : default((string, bool)), (Account P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Alias = P_1;
				}
			}, new Tuple<Func<Account, object>, string>[1]
			{
				new Tuple<Func<Account, object>, string>((Account P_0) => P_0, "Alias")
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
			label2.SetBinding(Label.TextProperty, typedBinding7);
			label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.CharacterWrap);
			label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			dynamicResourceExtension6.Key = "Default100";
			XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
			xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(59, 49)));
			DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
			((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
			label2.SetValue(Label.FontSizeProperty, 16.0);
			label2.SetValue(View.MarginProperty, new Thickness(15.0, 10.0, 0.0, 0.0));
			label2.SetValue(Label.PaddingProperty, new Thickness(0.0));
			label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
			grid3.Children.Add(label2);
			label3.SetValue(Grid.RowProperty, 1);
			label3.SetValue(Grid.ColumnProperty, 1);
			bindingExtension8.Path = "Masked";
			bindingExtension8.TypedBinding = new TypedBinding<Account, string>((Account P_0) => (P_0 != null) ? (P_0.Masked, true) : default((string, bool)), (Account P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Masked = P_1;
				}
			}, new Tuple<Func<Account, object>, string>[1]
			{
				new Tuple<Func<Account, object>, string>((Account P_0) => P_0, "Masked")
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
			label3.SetBinding(Label.TextProperty, typedBinding8);
			label3.SetValue(Label.LineBreakModeProperty, LineBreakMode.HeadTruncation);
			label3.SetValue(View.MarginProperty, new Thickness(15.0, 0.0, 0.0, 0.0));
			label3.SetValue(Label.PaddingProperty, new Thickness(0.0));
			dynamicResourceExtension7.Key = "Default80";
			XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
			xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(71, 49)));
			DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
			label3.SetValue(Label.FontSizeProperty, 12.0);
			grid3.Children.Add(label3);
			boxView2.SetValue(Grid.RowProperty, 3);
			boxView2.SetValue(Grid.ColumnSpanProperty, 2);
			boxView2.SetValue(View.MarginProperty, new Thickness(0.0, 15.0, 0.0, 0.0));
			dynamicResourceExtension8.Key = "LineStyle";
			XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
			xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(77, 49)));
			DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
			((IDynamicResourceHandler)boxView2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource8.Key);
			grid3.Children.Add(boxView2);
			return grid3;
		};
		collectionView.SetValue(ItemsView.ItemTemplateProperty, dataTemplate);
		grid.Children.Add(collectionView);
		stackLayout.SetValue(Grid.RowProperty, 3);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		stackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 0.0));
		button.SetValue(Grid.RowProperty, 3);
		bindingExtension2.Path = "IsVisibleAddCard";
		bindingExtension2.TypedBinding = new TypedBinding<MyCardsPageViewModel, bool>((MyCardsPageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleAddCard, true) : default((bool, bool)), (MyCardsPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleAddCard = P_1;
			}
		}, new Tuple<Func<MyCardsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyCardsPageViewModel, object>, string>((MyCardsPageViewModel P_0) => P_0, "IsVisibleAddCard")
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
		button.SetBinding(VisualElement.IsVisibleProperty, typedBinding2);
		button.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension5.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(100, 37)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource5.Key);
		bindingExtension3.Path = "RegisterCardCommand";
		bindingExtension3.TypedBinding = new TypedBinding<MyCardsPageViewModel, IAsyncRelayCommand>((MyCardsPageViewModel P_0) => (P_0 != null) ? (P_0.RegisterCardCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<MyCardsPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyCardsPageViewModel, object>, string>((MyCardsPageViewModel P_0) => P_0, "RegisterCardCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding3);
		button.SetValue(Button.TextProperty, "Agregar tarjeta");
		stackLayout.Children.Add(button);
		grid.Children.Add(stackLayout);
		border.SetValue(Border.ContentProperty, grid);
		scrollView.Content = border;
		grid2.Children.Add(scrollView);
		myCardsPage.SetValue(ContentPage.ContentProperty, grid2);
	}
}
