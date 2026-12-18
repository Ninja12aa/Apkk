using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Converters;
using Colibri.App.Models.Controls;
using Colibri.App.ViewModels.Home.Transfer;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Home.Transfer;

[XamlFilePath("Features/Home/Transfer/OriginAccount.xaml")]
public class OriginAccount : BasePage
{
	public OriginAccount(OriginAccountViewModel vm)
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
		StringToImageSourceConverter value2 = new StringToImageSourceConverter();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DataTemplate dataTemplate = new DataTemplate();
		CollectionView collectionView = new CollectionView();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		Button button2 = new Button();
		StackLayout stackLayout2 = new StackLayout();
		Grid grid = new Grid();
		Border border = new Border();
		Grid grid2 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid3 = new Grid();
		OriginAccount originAccount;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(originAccount = this) ?? new NameScope());
		NameScope.SetNameScope(originAccount, nameScope);
		grid3.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		collectionView.transientNamescope = nameScope;
		stackLayout2.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)originAccount).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		originAccount.SetValue(Page.TitleProperty, "OriginAccount");
		originAccount.Resources.Add("stringToBxlIconConverter", value);
		originAccount.Resources.Add("stringToImageSourceConverter", value2);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid3.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid2).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "LBTSOA";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 20)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(33, 20)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-OriginAccount");
		grid2.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension5.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(41, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource5.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		stackLayout.SetValue(Grid.RowProperty, 0);
		collectionView.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		bindingExtension.Path = "OriginAccounts";
		bindingExtension.TypedBinding = new TypedBinding<OriginAccountViewModel, IEnumerable<ActionItem>>((OriginAccountViewModel P_0) => (P_0 != null) ? (P_0.OriginAccounts, true) : default((IEnumerable<ActionItem>, bool)), (OriginAccountViewModel P_0, IEnumerable<ActionItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.OriginAccounts = P_1;
			}
		}, new Tuple<Func<OriginAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<OriginAccountViewModel, object>, string>((OriginAccountViewModel P_0) => P_0, "OriginAccounts")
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
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(54, 33)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)collectionView).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource6.Key);
		collectionView.SetValue(Element.AutomationIdProperty, "List-OriginAccount");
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
		NameScope _scope56 = nameScope;
		NameScope _scope57 = nameScope;
		NameScope _scope58 = nameScope;
		NameScope _scope59 = nameScope;
		NameScope _scope60 = nameScope;
		NameScope _scope61 = nameScope;
		NameScope _scope62 = nameScope;
		NameScope _scope63 = nameScope;
		NameScope _scope64 = nameScope;
		NameScope _scope65 = nameScope;
		NameScope _scope66 = nameScope;
		NameScope _scope67 = nameScope;
		NameScope _scope68 = nameScope;
		NameScope _scope69 = nameScope;
		NameScope _scope70 = nameScope;
		NameScope _scope71 = nameScope;
		NameScope _scope72 = nameScope;
		NameScope _scope73 = nameScope;
		NameScope _scope74 = nameScope;
		NameScope _scope75 = nameScope;
		NameScope _scope76 = nameScope;
		NameScope _scope77 = nameScope;
		NameScope _scope78 = nameScope;
		NameScope _scope79 = nameScope;
		object[] array = new object[0 + 9];
		array[0] = dataTemplate;
		array[1] = collectionView;
		array[2] = stackLayout;
		array[3] = grid;
		array[4] = border;
		array[5] = grid2;
		array[6] = scrollView;
		array[7] = grid3;
		array[8] = originAccount;
		object[] parentValues = array;
		OriginAccount root = originAccount;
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
			NameScope nameScope58 = _scope56;
			NameScope nameScope59 = _scope57;
			NameScope nameScope60 = _scope58;
			NameScope nameScope61 = _scope59;
			NameScope nameScope62 = _scope60;
			NameScope nameScope63 = _scope61;
			NameScope nameScope64 = _scope62;
			NameScope nameScope65 = _scope63;
			NameScope nameScope66 = _scope64;
			NameScope nameScope67 = _scope65;
			NameScope nameScope68 = _scope66;
			NameScope nameScope69 = _scope67;
			NameScope nameScope70 = _scope68;
			NameScope nameScope71 = _scope69;
			NameScope nameScope72 = _scope70;
			NameScope nameScope73 = _scope71;
			NameScope nameScope74 = _scope72;
			NameScope nameScope75 = _scope73;
			NameScope nameScope76 = _scope74;
			NameScope nameScope77 = _scope75;
			NameScope nameScope78 = _scope76;
			NameScope nameScope79 = _scope77;
			NameScope nameScope80 = _scope78;
			NameScope nameScope81 = _scope79;
			BindingExtension bindingExtension4 = new BindingExtension();
			BindingExtension bindingExtension5 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
			BindingExtension bindingExtension6 = new BindingExtension();
			Image image = new Image();
			BindingExtension bindingExtension7 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
			Label label2 = new Label();
			BindingExtension bindingExtension8 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
			Label label3 = new Label();
			StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
			BindingExtension bindingExtension9 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
			FontImageSource fontImageSource = new FontImageSource();
			Image image2 = new Image();
			Grid grid4 = new Grid();
			NameScope nameScope82 = new NameScope();
			NameScope.SetNameScope(grid4, nameScope82);
			tapGestureRecognizer.transientNamescope = nameScope82;
			image.transientNamescope = nameScope82;
			label2.transientNamescope = nameScope82;
			label3.transientNamescope = nameScope82;
			image2.transientNamescope = nameScope82;
			fontImageSource.transientNamescope = nameScope82;
			grid4.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 30.0));
			grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
			grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			tapGestureRecognizer.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
			bindingExtension4.Path = "Command";
			bindingExtension4.TypedBinding = new TypedBinding<ActionItem, ICommand>((ActionItem P_0) => (P_0 != null) ? (P_0.Command, true) : default((ICommand, bool)), (ActionItem P_0, ICommand P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Command = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "Command")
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
			bindingExtension5.TypedBinding = new TypedBinding<ActionItem, ActionItem>((ActionItem P_0) => (P_0, true), null, null);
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
			grid4.GestureRecognizers.Add(tapGestureRecognizer);
			image.SetValue(Grid.RowSpanProperty, 2);
			image.SetValue(Grid.ColumnProperty, 0);
			image.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
			staticResourceExtension.Key = "stringToImageSourceConverter";
			StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension
			{
				Key = "stringToImageSourceConverter"
			};
			XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
			Type? typeFromHandle = typeof(IProvideValueTarget);
			int num;
			object[] array2 = new object[(num = parentValues.Length) + 3];
			Array.Copy(parentValues, 0, array2, 3, num);
			array2[0] = bindingExtension6;
			array2[1] = image;
			array2[2] = grid4;
			object service;
			xamlServiceProvider10.Add(typeFromHandle, service = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
			{
				nameScope82, nameScope82, nameScope82, nameScope82, nameScope57, nameScope49, nameScope47, nameScope43, nameScope36, nameScope20,
				nameScope17, nameScope13, nameScope2
			}, root));
			xamlServiceProvider10.Add(typeof(IReferenceProvider), service);
			xamlServiceProvider10.Add(typeof(IRootObjectProvider), service);
			xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(66, 53)));
			object converter = staticResourceExtension3.ProvideValue(xamlServiceProvider10);
			bindingExtension6.Converter = (IValueConverter)converter;
			bindingExtension6.Path = "ImageLeft";
			bindingExtension6.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.ImageLeft, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.ImageLeft = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "ImageLeft")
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
			image.SetBinding(Image.SourceProperty, typedBinding6);
			image.SetValue(VisualElement.HeightRequestProperty, 45.0);
			image.SetValue(VisualElement.MaximumWidthRequestProperty, 64.0);
			image.SetValue(Element.AutomationIdProperty, "ImgLeft-OriginAccount");
			grid4.Children.Add(image);
			label2.SetValue(Grid.RowProperty, 0);
			label2.SetValue(Grid.ColumnProperty, 1);
			bindingExtension7.Path = "Text";
			bindingExtension7.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.Text, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Text = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "Text")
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
			label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
			label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			dynamicResourceExtension10.Key = "Default100";
			XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
			xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(78, 53)));
			DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider11);
			((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource10.Key);
			label2.SetValue(Label.FontSizeProperty, 16.0);
			label2.SetValue(View.MarginProperty, new Thickness(10.0, 0.0, 0.0, 0.0));
			label2.SetValue(Label.PaddingProperty, new Thickness(0.0));
			label2.SetValue(Element.AutomationIdProperty, "LblText-OriginAccount");
			grid4.Children.Add(label2);
			label3.SetValue(Grid.RowProperty, 1);
			label3.SetValue(Grid.ColumnProperty, 1);
			bindingExtension8.Path = "Detail";
			bindingExtension8.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.Detail, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Detail = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "Detail")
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
			label3.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
			label3.SetValue(View.MarginProperty, new Thickness(10.0, 0.0, 0.0, 0.0));
			label3.SetValue(Label.PaddingProperty, new Thickness(0.0));
			dynamicResourceExtension11.Key = "Default80";
			XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
			xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(91, 53)));
			DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider12);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
			label3.SetValue(Label.FontSizeProperty, 12.0);
			label3.SetValue(Element.AutomationIdProperty, "LbDetail-OriginAccount");
			grid4.Children.Add(label3);
			image2.SetValue(Grid.RowSpanProperty, 2);
			image2.SetValue(Grid.ColumnProperty, 2);
			image2.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
			image2.SetValue(Element.AutomationIdProperty, "ImgRight-OriginAccount");
			fontImageSource.SetValue(FontImageSource.FontFamilyProperty, "BroxelIcons");
			staticResourceExtension2.Key = "stringToBxlIconConverter";
			StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension
			{
				Key = "stringToBxlIconConverter"
			};
			XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IProvideValueTarget);
			int num2;
			object[] array3 = new object[(num2 = parentValues.Length) + 4];
			Array.Copy(parentValues, 0, array3, 4, num2);
			array3[0] = bindingExtension9;
			array3[1] = fontImageSource;
			array3[2] = image2;
			array3[3] = grid4;
			object service2;
			xamlServiceProvider13.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[14]
			{
				nameScope82, nameScope82, nameScope82, nameScope82, nameScope82, nameScope57, nameScope49, nameScope47, nameScope43, nameScope36,
				nameScope20, nameScope17, nameScope13, nameScope2
			}, root));
			xamlServiceProvider13.Add(typeof(IReferenceProvider), service2);
			xamlServiceProvider13.Add(typeof(IRootObjectProvider), service2);
			xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(103, 61)));
			object converter2 = staticResourceExtension4.ProvideValue(xamlServiceProvider13);
			bindingExtension9.Converter = (IValueConverter)converter2;
			bindingExtension9.Path = "ImageRight";
			bindingExtension9.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.ImageRight, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.ImageRight = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "ImageRight")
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
			fontImageSource.SetBinding(FontImageSource.GlyphProperty, typedBinding9);
			dynamicResourceExtension12.Key = "TxtContrast";
			XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
			xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(104, 61)));
			DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider14);
			((IDynamicResourceHandler)fontImageSource).SetDynamicResource(FontImageSource.ColorProperty, dynamicResource12.Key);
			fontImageSource.SetValue(FontImageSource.SizeProperty, 22.0);
			image2.SetValue(Image.SourceProperty, fontImageSource);
			grid4.Children.Add(image2);
			return grid4;
		};
		collectionView.SetValue(ItemsView.ItemTemplateProperty, dataTemplate);
		stackLayout.Children.Add(collectionView);
		grid.Children.Add(stackLayout);
		stackLayout2.SetValue(Grid.RowProperty, 1);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		button.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension7.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(126, 34)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource7.Key);
		bindingExtension2.Path = "AddCardCommand";
		bindingExtension2.TypedBinding = new TypedBinding<OriginAccountViewModel, IAsyncRelayCommand>((OriginAccountViewModel P_0) => (P_0 != null) ? (P_0.AddCardCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<OriginAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<OriginAccountViewModel, object>, string>((OriginAccountViewModel P_0) => P_0, "AddCardCommand")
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
		button.SetValue(Button.TextProperty, "Agregar tarjeta");
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnAddCard-OriginAccount");
		stackLayout2.Children.Add(button);
		button2.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension8.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(134, 34)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource8.Key);
		dynamicResourceExtension9.Key = "BNTCL";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(135, 34)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource9.Key);
		bindingExtension3.Path = "CancelCommand";
		bindingExtension3.TypedBinding = new TypedBinding<OriginAccountViewModel, IAsyncRelayCommand>((OriginAccountViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<OriginAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<OriginAccountViewModel, object>, string>((OriginAccountViewModel P_0) => P_0, "CancelCommand")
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
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnCancel-OriginAccount");
		stackLayout2.Children.Add(button2);
		grid.Children.Add(stackLayout2);
		border.SetValue(Border.ContentProperty, grid);
		grid2.Children.Add(border);
		scrollView.Content = grid2;
		grid3.Children.Add(scrollView);
		originAccount.SetValue(ContentPage.ContentProperty, grid3);
	}
}
