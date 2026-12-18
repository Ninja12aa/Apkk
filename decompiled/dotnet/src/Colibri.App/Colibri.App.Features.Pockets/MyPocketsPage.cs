using System;
using System.CodeDom.Compiler;
using System.Collections.ObjectModel;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Converters;
using Colibri.App.Controls.Image;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Pockets;
using FFImageLoading.Maui;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Pockets;

[XamlFilePath("Features/Pockets/MyPocketsPage.xaml")]
public class MyPocketsPage : BasePage
{
	public MyPocketsPage(MyPocketsViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		StringToBxlIconConverter value = new StringToBxlIconConverter();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DataTemplate dataTemplate = new DataTemplate();
		CollectionView collectionView = new CollectionView();
		Border border = new Border();
		Grid grid = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid2 = new Grid();
		MyPocketsPage myPocketsPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(myPocketsPage = this) ?? new NameScope());
		NameScope.SetNameScope(myPocketsPage, nameScope);
		grid2.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		collectionView.transientNamescope = nameScope;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(14, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)myPocketsPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		myPocketsPage.Resources.Add("stringToBxlIconConverter", value);
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid2.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(25, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.RowProperty, 0);
		label.SetValue(Label.TextProperty, "Seleccionar Monedero");
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension3.Key = "Default80";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(32, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-SelectPocket");
		grid.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension4.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(41, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource4.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		collectionView.SetValue(SelectableItemsView.SelectionModeProperty, SelectionMode.None);
		collectionView.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		bindingExtension.Path = "PocketList";
		bindingExtension.TypedBinding = new TypedBinding<MyPocketsViewModel, ObservableCollection<Pocket>>((MyPocketsViewModel P_0) => (P_0 != null) ? (P_0.PocketList, true) : default((ObservableCollection<Pocket>, bool)), (MyPocketsViewModel P_0, ObservableCollection<Pocket> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.PocketList = P_1;
			}
		}, new Tuple<Func<MyPocketsViewModel, object>, string>[1]
		{
			new Tuple<Func<MyPocketsViewModel, object>, string>((MyPocketsViewModel P_0) => P_0, "PocketList")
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
		object[] array = new object[0 + 7];
		array[0] = dataTemplate;
		array[1] = collectionView;
		array[2] = border;
		array[3] = grid;
		array[4] = scrollView;
		array[5] = grid2;
		array[6] = myPocketsPage;
		object[] parentValues = array;
		MyPocketsPage root = myPocketsPage;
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
			BindingExtension bindingExtension2 = new BindingExtension();
			BindingExtension bindingExtension3 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			BindingExtension bindingExtension4 = new BindingExtension();
			CustomCachedImage customCachedImage = new CustomCachedImage();
			BindingExtension bindingExtension5 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
			Label label2 = new Label();
			BindingExtension bindingExtension6 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
			Label label3 = new Label();
			BindingExtension bindingExtension7 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
			Label label4 = new Label();
			BindingExtension bindingExtension8 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
			Label label5 = new Label();
			HorizontalStackLayout horizontalStackLayout = new HorizontalStackLayout();
			string value2 = "\uf054";
			DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
			FontImageSource fontImageSource = new FontImageSource();
			Image image = new Image();
			DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
			BoxView boxView = new BoxView();
			Grid grid3 = new Grid();
			NameScope value3 = new NameScope();
			NameScope.SetNameScope(grid3, value3);
			tapGestureRecognizer.transientNamescope = value3;
			customCachedImage.transientNamescope = value3;
			label2.transientNamescope = value3;
			horizontalStackLayout.transientNamescope = value3;
			label3.transientNamescope = value3;
			label4.transientNamescope = value3;
			label5.transientNamescope = value3;
			image.transientNamescope = value3;
			fontImageSource.transientNamescope = value3;
			boxView.transientNamescope = value3;
			grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
			grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			grid3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 10.0));
			grid3.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
			bindingExtension2.Path = "SelectedPocketCommand";
			bindingExtension2.TypedBinding = new TypedBinding<Pocket, ICommand>((Pocket P_0) => (P_0 != null) ? (P_0.SelectedPocketCommand, true) : default((ICommand, bool)), (Pocket P_0, ICommand P_1) =>
			{
				if (P_0 != null)
				{
					P_0.SelectedPocketCommand = P_1;
				}
			}, new Tuple<Func<Pocket, object>, string>[1]
			{
				new Tuple<Func<Pocket, object>, string>((Pocket P_0) => P_0, "SelectedPocketCommand")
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
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding2);
			bindingExtension3.Path = ".";
			bindingExtension3.TypedBinding = new TypedBinding<Pocket, Pocket>((Pocket P_0) => (P_0, true), null, null);
			bindingExtension3.TypedBinding.Mode = bindingExtension3.Mode;
			bindingExtension3.TypedBinding.Converter = bindingExtension3.Converter;
			bindingExtension3.TypedBinding.ConverterParameter = bindingExtension3.ConverterParameter;
			bindingExtension3.TypedBinding.StringFormat = bindingExtension3.StringFormat;
			bindingExtension3.TypedBinding.Source = bindingExtension3.Source;
			bindingExtension3.TypedBinding.UpdateSourceEventName = bindingExtension3.UpdateSourceEventName;
			bindingExtension3.TypedBinding.FallbackValue = bindingExtension3.FallbackValue;
			bindingExtension3.TypedBinding.TargetNullValue = bindingExtension3.TargetNullValue;
			BindingBase typedBinding3 = bindingExtension3.TypedBinding;
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding3);
			grid3.GestureRecognizers.Add(tapGestureRecognizer);
			customCachedImage.SetValue(Grid.RowProperty, 0);
			customCachedImage.SetValue(Grid.RowSpanProperty, 2);
			customCachedImage.SetValue(Grid.ColumnProperty, 0);
			bindingExtension4.Path = "ImagePocketSmall";
			bindingExtension4.TypedBinding = new TypedBinding<Pocket, string>((Pocket P_0) => (P_0 != null) ? (P_0.ImagePocketSmall, true) : default((string, bool)), (Pocket P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.ImagePocketSmall = P_1;
				}
			}, new Tuple<Func<Pocket, object>, string>[1]
			{
				new Tuple<Func<Pocket, object>, string>((Pocket P_0) => P_0, "ImagePocketSmall")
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
			customCachedImage.SetBinding(CachedImage.SourceProperty, typedBinding4);
			customCachedImage.SetValue(VisualElement.HeightRequestProperty, 48.0);
			customCachedImage.SetValue(VisualElement.WidthRequestProperty, 48.0);
			customCachedImage.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			customCachedImage.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 15.0, 0.0));
			customCachedImage.SetValue(CachedImage.ErrorPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
			customCachedImage.SetValue(CachedImage.LoadingPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
			grid3.Children.Add(customCachedImage);
			label2.SetValue(Grid.RowProperty, 0);
			label2.SetValue(Grid.ColumnProperty, 1);
			bindingExtension5.Path = "Description";
			bindingExtension5.TypedBinding = new TypedBinding<Pocket, string>((Pocket P_0) => (P_0 != null) ? (P_0.Description, true) : default((string, bool)), (Pocket P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Description = P_1;
				}
			}, new Tuple<Func<Pocket, object>, string>[1]
			{
				new Tuple<Func<Pocket, object>, string>((Pocket P_0) => P_0, "Description")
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
			label2.SetBinding(Label.TextProperty, typedBinding5);
			label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
			label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			dynamicResourceExtension5.Key = "Default100";
			XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
			xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(78, 41)));
			DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
			((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
			label2.SetValue(Label.FontSizeProperty, 16.0);
			label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
			label2.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 2.0));
			grid3.Children.Add(label2);
			horizontalStackLayout.SetValue(Grid.RowProperty, 1);
			horizontalStackLayout.SetValue(Grid.ColumnProperty, 1);
			horizontalStackLayout.SetValue(StackBase.SpacingProperty, 4.0);
			horizontalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
			bindingExtension6.Path = "CurrencySymbol";
			bindingExtension6.TypedBinding = new TypedBinding<Pocket, string>((Pocket P_0) => (P_0 != null) ? (P_0.CurrencySymbol, true) : default((string, bool)), (Pocket P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.CurrencySymbol = P_1;
				}
			}, new Tuple<Func<Pocket, object>, string>[1]
			{
				new Tuple<Func<Pocket, object>, string>((Pocket P_0) => P_0, "CurrencySymbol")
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
			label3.SetBinding(Label.TextProperty, typedBinding6);
			dynamicResourceExtension6.Key = "Default100";
			XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
			xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(91, 45)));
			DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
			label3.SetValue(Label.FontSizeProperty, 14.0);
			label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			horizontalStackLayout.Children.Add(label3);
			bindingExtension7.Path = "BalanceLabel";
			bindingExtension7.TypedBinding = new TypedBinding<Pocket, string>((Pocket P_0) => (P_0 != null) ? (P_0.BalanceLabel, true) : default((string, bool)), null, new Tuple<Func<Pocket, object>, string>[1]
			{
				new Tuple<Func<Pocket, object>, string>((Pocket P_0) => P_0, "BalanceLabel")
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
			dynamicResourceExtension7.Key = "Default100";
			XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
			xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(96, 45)));
			DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
			((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
			label4.SetValue(Label.FontSizeProperty, 14.0);
			label4.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			horizontalStackLayout.Children.Add(label4);
			bindingExtension8.Path = "CurrencyCode";
			bindingExtension8.TypedBinding = new TypedBinding<Pocket, string>((Pocket P_0) => (P_0 != null) ? (P_0.CurrencyCode, true) : default((string, bool)), (Pocket P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.CurrencyCode = P_1;
				}
			}, new Tuple<Func<Pocket, object>, string>[1]
			{
				new Tuple<Func<Pocket, object>, string>((Pocket P_0) => P_0, "CurrencyCode")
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
			label5.SetBinding(Label.TextProperty, typedBinding8);
			dynamicResourceExtension8.Key = "Default80";
			XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
			xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(101, 45)));
			DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
			((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
			label5.SetValue(Label.FontSizeProperty, 12.0);
			label5.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			horizontalStackLayout.Children.Add(label5);
			grid3.Children.Add(horizontalStackLayout);
			image.SetValue(Grid.RowProperty, 0);
			image.SetValue(Grid.RowSpanProperty, 2);
			image.SetValue(Grid.ColumnProperty, 2);
			image.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			image.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
			image.SetValue(View.MarginProperty, new Thickness(10.0, 0.0, 0.0, 0.0));
			fontImageSource.SetValue(FontImageSource.FontFamilyProperty, "FASolid");
			fontImageSource.SetValue(FontImageSource.GlyphProperty, value2);
			dynamicResourceExtension9.Key = "TxtContrast";
			XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
			xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(118, 49)));
			DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
			((IDynamicResourceHandler)fontImageSource).SetDynamicResource(FontImageSource.ColorProperty, dynamicResource9.Key);
			fontImageSource.SetValue(FontImageSource.SizeProperty, 22.0);
			image.SetValue(Image.SourceProperty, fontImageSource);
			grid3.Children.Add(image);
			boxView.SetValue(Grid.RowProperty, 2);
			boxView.SetValue(Grid.ColumnSpanProperty, 3);
			boxView.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 0.0));
			dynamicResourceExtension10.Key = "LineStyle";
			XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
			xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(128, 41)));
			DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
			((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource10.Key);
			grid3.Children.Add(boxView);
			return grid3;
		};
		collectionView.SetValue(ItemsView.ItemTemplateProperty, dataTemplate);
		border.SetValue(Border.ContentProperty, collectionView);
		grid.Children.Add(border);
		scrollView.Content = grid;
		grid2.Children.Add(scrollView);
		myPocketsPage.SetValue(ContentPage.ContentProperty, grid2);
	}
}
