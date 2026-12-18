using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Converters;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Movements.Clarifications;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Movements.Clarifications;

[XamlFilePath("Features/Movements/Clarifications/GeneralConditionsPage.xaml")]
public class GeneralConditionsPage : BasePage
{
	private readonly GeneralConditionsViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Button buttonMovements2;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Button buttonDetail;

	public GeneralConditionsPage(GeneralConditionsViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		_vm = vm;
		BindingContext = vm;
	}

	public void LoadInitialData(Clarification clarification, Account account)
	{
		_vm.LoadInitialData(clarification, account);
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("buttonMovements2")]
	[MemberNotNull("buttonDetail")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		EnumToBoolConverter value = new EnumToBoolConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		string value2 = "\uf06a";
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Label label2 = new Label();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label3 = new Label();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		BindingExtension bindingExtension2 = new BindingExtension();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label4 = new Label();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		Label label5 = new Label();
		Grid grid = new Grid();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Label label6 = new Label();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label7 = new Label();
		Grid grid2 = new Grid();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Label label8 = new Label();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Label label9 = new Label();
		Grid grid3 = new Grid();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label10 = new Label();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Span span = new Span();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		Span span2 = new Span();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Span span3 = new Span();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		Span span4 = new Span();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		Span span5 = new Span();
		FormattedString formattedString = new FormattedString();
		Label label11 = new Label();
		Grid grid4 = new Grid();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		Label label12 = new Label();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		Label label13 = new Label();
		Grid grid5 = new Grid();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		Label label14 = new Label();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension28 = new DynamicResourceExtension();
		Label label15 = new Label();
		Grid grid6 = new Grid();
		DynamicResourceExtension dynamicResourceExtension29 = new DynamicResourceExtension();
		Label label16 = new Label();
		DynamicResourceExtension dynamicResourceExtension30 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension31 = new DynamicResourceExtension();
		Label label17 = new Label();
		Grid grid7 = new Grid();
		VerticalStackLayout verticalStackLayout3 = new VerticalStackLayout();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension32 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension33 = new DynamicResourceExtension();
		Span span6 = new Span();
		DynamicResourceExtension dynamicResourceExtension34 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension35 = new DynamicResourceExtension();
		Span span7 = new Span();
		DynamicResourceExtension dynamicResourceExtension36 = new DynamicResourceExtension();
		Span span8 = new Span();
		DynamicResourceExtension dynamicResourceExtension37 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension38 = new DynamicResourceExtension();
		Span span9 = new Span();
		FormattedString formattedString2 = new FormattedString();
		BindingExtension bindingExtension7 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		Label label18 = new Label();
		VerticalStackLayout verticalStackLayout4 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension39 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension40 = new DynamicResourceExtension();
		Label label19 = new Label();
		DynamicResourceExtension dynamicResourceExtension41 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension42 = new DynamicResourceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension43 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension44 = new DynamicResourceExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		Button button2 = new Button();
		StackLayout stackLayout = new StackLayout();
		Grid grid8 = new Grid();
		Border border = new Border();
		Grid grid9 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid10 = new Grid();
		GeneralConditionsPage generalConditionsPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(generalConditionsPage = this) ?? new NameScope());
		NameScope.SetNameScope(generalConditionsPage, nameScope);
		grid10.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid9.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid8.transientNamescope = nameScope;
		verticalStackLayout4.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		verticalStackLayout2.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		label7.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		label9.transientNamescope = nameScope;
		grid4.transientNamescope = nameScope;
		label10.transientNamescope = nameScope;
		label11.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		span3.transientNamescope = nameScope;
		span4.transientNamescope = nameScope;
		span5.transientNamescope = nameScope;
		verticalStackLayout3.transientNamescope = nameScope;
		grid5.transientNamescope = nameScope;
		label12.transientNamescope = nameScope;
		label13.transientNamescope = nameScope;
		grid6.transientNamescope = nameScope;
		label14.transientNamescope = nameScope;
		label15.transientNamescope = nameScope;
		grid7.transientNamescope = nameScope;
		label16.transientNamescope = nameScope;
		label17.transientNamescope = nameScope;
		label18.transientNamescope = nameScope;
		formattedString2.transientNamescope = nameScope;
		span6.transientNamescope = nameScope;
		span7.transientNamescope = nameScope;
		span8.transientNamescope = nameScope;
		span9.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		label19.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("buttonMovements2", (object)button);
		if (button.StyleId == null)
		{
			button.StyleId = "buttonMovements2";
		}
		button2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("buttonDetail", (object)button2);
		if (button2.StyleId == null)
		{
			button2.StyleId = "buttonDetail";
		}
		buttonMovements2 = button;
		buttonDetail = button2;
		generalConditionsPage.Resources = resourceDictionary;
		resourceDictionary.Add("EnumToBoolConverter", value);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(7, 17)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)generalConditionsPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		generalConditionsPage.Resources = resourceDictionary;
		grid10.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid10.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid9.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension2.Key = "LBTGC";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(27, 21)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource2.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension3.Key = "Default80";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Element.AutomationIdProperty, "LblTitle-ConfirmData");
		grid9.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension4.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(38, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource4.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid8.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		verticalStackLayout4.SetValue(Grid.RowProperty, 0);
		verticalStackLayout4.SetValue(StackBase.SpacingProperty, 20.0);
		verticalStackLayout.SetValue(StackBase.SpacingProperty, 10.0);
		verticalStackLayout.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(Label.TextProperty, value2);
		label2.SetValue(Label.FontSizeProperty, 40.0);
		label2.SetValue(Label.PaddingProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension5.Key = "Primary30";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(54, 37)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label2.SetValue(Label.FontFamilyProperty, "FASolid");
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout.Children.Add(label2);
		bindingExtension.Path = "TitleDescription";
		bindingExtension.TypedBinding = new TypedBinding<GeneralConditionsViewModel, string>((GeneralConditionsViewModel P_0) => (P_0 != null) ? (P_0.TitleDescription, true) : default((string, bool)), (GeneralConditionsViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.TitleDescription = P_1;
			}
		}, new Tuple<Func<GeneralConditionsViewModel, object>, string>[1]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "TitleDescription")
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
		label3.SetBinding(Label.TextProperty, typedBinding);
		dynamicResourceExtension6.Key = "Default80";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(59, 37)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label3.SetValue(Label.FontSizeProperty, 20.0);
		label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		verticalStackLayout.Children.Add(label3);
		verticalStackLayout4.Children.Add(verticalStackLayout);
		verticalStackLayout2.SetValue(StackBase.SpacingProperty, 10.0);
		verticalStackLayout2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		bindingExtension2.Path = "IsClarification";
		bindingExtension2.TypedBinding = new TypedBinding<GeneralConditionsViewModel, bool>((GeneralConditionsViewModel P_0) => (P_0 != null) ? (P_0.IsClarification, true) : default((bool, bool)), (GeneralConditionsViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsClarification = P_1;
			}
		}, new Tuple<Func<GeneralConditionsViewModel, object>, string>[1]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "IsClarification")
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
		verticalStackLayout2.SetBinding(VisualElement.IsVisibleProperty, typedBinding2);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(new GridLength(20.0)), new ColumnDefinition(GridLength.Star)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		staticResourceExtension.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 10];
		array[0] = bindingExtension3;
		array[1] = grid;
		array[2] = verticalStackLayout2;
		array[3] = verticalStackLayout4;
		array[4] = grid8;
		array[5] = border;
		array[6] = grid9;
		array[7] = scrollView;
		array[8] = grid10;
		array[9] = generalConditionsPage;
		object service;
		xamlServiceProvider7.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, generalConditionsPage));
		xamlServiceProvider7.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider7.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(73, 37)));
		object converter = staticResourceExtension4.ProvideValue(xamlServiceProvider7);
		bindingExtension3.Converter = (IValueConverter)converter;
		bindingExtension3.ConverterParameter = "AtmWithdrawalUnsuccessful,AtmWithdrawalUnrecognized";
		bindingExtension3.Path = "ClarificationData.ClarificationType";
		bindingExtension3.TypedBinding = new TypedBinding<GeneralConditionsViewModel, TypeOfClarification>((GeneralConditionsViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((GeneralConditionsViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (GeneralConditionsViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((GeneralConditionsViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<GeneralConditionsViewModel, object>, string>[2]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		grid.SetBinding(VisualElement.IsVisibleProperty, typedBinding3);
		label4.SetValue(Label.TextProperty, "•");
		label4.SetValue(Label.FontSizeProperty, Device.GetNamedSize(NamedSize.Medium, label4.GetType()));
		dynamicResourceExtension7.Key = "Default80";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(77, 41)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label4.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label4.SetValue(Grid.ColumnProperty, 0);
		grid.Children.Add(label4);
		dynamicResourceExtension8.Key = "LBL_CLA_INCARD";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(82, 41)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextProperty, dynamicResource8.Key);
		label5.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		label5.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension9.Key = "Default80";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(85, 41)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
		label5.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label5.SetValue(Grid.ColumnProperty, 1);
		grid.Children.Add(label5);
		verticalStackLayout2.Children.Add(grid);
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(new GridLength(20.0)), new ColumnDefinition(GridLength.Star)));
		grid2.SetValue(View.MarginProperty, new Thickness(0.0));
		staticResourceExtension2.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension5 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 10];
		array2[0] = bindingExtension4;
		array2[1] = grid2;
		array2[2] = verticalStackLayout2;
		array2[3] = verticalStackLayout4;
		array2[4] = grid8;
		array2[5] = border;
		array2[6] = grid9;
		array2[7] = scrollView;
		array2[8] = grid10;
		array2[9] = generalConditionsPage;
		object service2;
		xamlServiceProvider11.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, generalConditionsPage));
		xamlServiceProvider11.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider11.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(93, 37)));
		object converter2 = staticResourceExtension5.ProvideValue(xamlServiceProvider11);
		bindingExtension4.Converter = (IValueConverter)converter2;
		bindingExtension4.ConverterParameter = "UnrecognizedCharge,AtmWithdrawalUnsuccessful,AtmWithdrawalUnrecognized";
		bindingExtension4.Path = "ClarificationData.ClarificationType";
		bindingExtension4.TypedBinding = new TypedBinding<GeneralConditionsViewModel, TypeOfClarification>((GeneralConditionsViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((GeneralConditionsViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (GeneralConditionsViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((GeneralConditionsViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<GeneralConditionsViewModel, object>, string>[2]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		grid2.SetBinding(VisualElement.IsVisibleProperty, typedBinding4);
		label6.SetValue(Label.TextProperty, "•");
		label6.SetValue(Label.FontSizeProperty, Device.GetNamedSize(NamedSize.Medium, label6.GetType()));
		dynamicResourceExtension10.Key = "Default80";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(97, 41)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource10.Key);
		label6.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label6.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label6.SetValue(Grid.ColumnProperty, 0);
		grid2.Children.Add(label6);
		dynamicResourceExtension11.Key = "LBTSDP";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(102, 41)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextProperty, dynamicResource11.Key);
		label7.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		label7.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension12.Key = "Default80";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(105, 41)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label7.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label7.SetValue(Grid.ColumnProperty, 1);
		grid2.Children.Add(label7);
		verticalStackLayout2.Children.Add(grid2);
		grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(new GridLength(20.0)), new ColumnDefinition(GridLength.Star)));
		grid3.SetValue(View.MarginProperty, new Thickness(0.0));
		label8.SetValue(Label.TextProperty, "•");
		label8.SetValue(Label.FontSizeProperty, Device.GetNamedSize(NamedSize.Medium, label8.GetType()));
		dynamicResourceExtension13.Key = "Default80";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(116, 41)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
		label8.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label8.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label8.SetValue(Grid.ColumnProperty, 0);
		grid3.Children.Add(label8);
		dynamicResourceExtension14.Key = "LBTOCR";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(121, 41)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextProperty, dynamicResource14.Key);
		label9.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		label9.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension15.Key = "Default80";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(124, 41)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource15.Key);
		label9.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label9.SetValue(Grid.ColumnProperty, 1);
		grid3.Children.Add(label9);
		verticalStackLayout2.Children.Add(grid3);
		grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(new GridLength(20.0)), new ColumnDefinition(GridLength.Star)));
		grid4.SetValue(View.MarginProperty, new Thickness(0.0));
		label10.SetValue(Label.TextProperty, "•");
		label10.SetValue(Label.FontSizeProperty, Device.GetNamedSize(NamedSize.Medium, label10.GetType()));
		dynamicResourceExtension16.Key = "Default80";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(134, 41)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label10.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label10.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label10.SetValue(Grid.ColumnProperty, 0);
		grid4.Children.Add(label10);
		label11.SetValue(Label.FontSizeProperty, 14.0);
		label11.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 20.0, 0.0));
		dynamicResourceExtension17.Key = "Default80";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(141, 41)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextColorProperty, dynamicResource17.Key);
		label11.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label11.SetValue(Grid.ColumnProperty, 1);
		dynamicResourceExtension18.Key = "MGTYR";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(146, 55)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextProperty, dynamicResource18.Key);
		formattedString.Spans.Add(span);
		dynamicResourceExtension19.Key = "MGTN";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(147, 55)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextProperty, dynamicResource19.Key);
		span2.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span2);
		dynamicResourceExtension20.Key = "MGTCCU";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(149, 55)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)span3).SetDynamicResource(Span.TextProperty, dynamicResource20.Key);
		formattedString.Spans.Add(span3);
		dynamicResourceExtension21.Key = "MGTAC";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(150, 55)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)span4).SetDynamicResource(Span.TextProperty, dynamicResource21.Key);
		span4.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span4);
		dynamicResourceExtension22.Key = "MGTIVA";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(152, 55)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)span5).SetDynamicResource(Span.TextProperty, dynamicResource22.Key);
		formattedString.Spans.Add(span5);
		label11.SetValue(Label.FormattedTextProperty, formattedString);
		grid4.Children.Add(label11);
		verticalStackLayout2.Children.Add(grid4);
		verticalStackLayout4.Children.Add(verticalStackLayout2);
		verticalStackLayout3.SetValue(StackBase.SpacingProperty, 10.0);
		verticalStackLayout3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		staticResourceExtension3.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension6 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 9];
		array3[0] = bindingExtension5;
		array3[1] = verticalStackLayout3;
		array3[2] = verticalStackLayout4;
		array3[3] = grid8;
		array3[4] = border;
		array3[5] = grid9;
		array3[6] = scrollView;
		array3[7] = grid10;
		array3[8] = generalConditionsPage;
		object service3;
		xamlServiceProvider25.Add(typeFromHandle3, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, generalConditionsPage));
		xamlServiceProvider25.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider25.Add(typeof(IRootObjectProvider), service3);
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(162, 33)));
		object converter3 = staticResourceExtension6.ProvideValue(xamlServiceProvider25);
		bindingExtension5.Converter = (IValueConverter)converter3;
		bindingExtension5.ConverterParameter = "ExpenseVerification";
		bindingExtension5.Path = "ClarificationData.ClarificationType";
		bindingExtension5.TypedBinding = new TypedBinding<GeneralConditionsViewModel, TypeOfClarification>((GeneralConditionsViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((GeneralConditionsViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (GeneralConditionsViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((GeneralConditionsViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<GeneralConditionsViewModel, object>, string>[2]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		verticalStackLayout3.SetBinding(VisualElement.IsVisibleProperty, typedBinding5);
		grid5.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(new GridLength(20.0)), new ColumnDefinition(GridLength.Star)));
		grid5.SetValue(View.MarginProperty, new Thickness(0.0));
		label12.SetValue(Label.TextProperty, "•");
		label12.SetValue(Label.FontSizeProperty, Device.GetNamedSize(NamedSize.Medium, label12.GetType()));
		dynamicResourceExtension23.Key = "Default80";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(169, 41)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)label12).SetDynamicResource(Label.TextColorProperty, dynamicResource23.Key);
		label12.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label12.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label12.SetValue(Grid.ColumnProperty, 0);
		grid5.Children.Add(label12);
		dynamicResourceExtension24.Key = "LBL_INFO_EV_1";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(174, 41)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)label13).SetDynamicResource(Label.TextProperty, dynamicResource24.Key);
		label13.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		label13.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension25.Key = "Default80";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(177, 41)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider28);
		((IDynamicResourceHandler)label13).SetDynamicResource(Label.TextColorProperty, dynamicResource25.Key);
		label13.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label13.SetValue(Grid.ColumnProperty, 1);
		grid5.Children.Add(label13);
		verticalStackLayout3.Children.Add(grid5);
		grid6.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(new GridLength(20.0)), new ColumnDefinition(GridLength.Star)));
		grid6.SetValue(View.MarginProperty, new Thickness(0.0));
		label14.SetValue(Label.TextProperty, "•");
		label14.SetValue(Label.FontSizeProperty, Device.GetNamedSize(NamedSize.Medium, label14.GetType()));
		dynamicResourceExtension26.Key = "Default80";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(187, 41)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider29);
		((IDynamicResourceHandler)label14).SetDynamicResource(Label.TextColorProperty, dynamicResource26.Key);
		label14.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label14.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label14.SetValue(Grid.ColumnProperty, 0);
		grid6.Children.Add(label14);
		dynamicResourceExtension27.Key = "LBL_INFO_EV_2";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(192, 41)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider30);
		((IDynamicResourceHandler)label15).SetDynamicResource(Label.TextProperty, dynamicResource27.Key);
		label15.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		label15.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension28.Key = "Default80";
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(195, 41)));
		DynamicResource dynamicResource28 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider31);
		((IDynamicResourceHandler)label15).SetDynamicResource(Label.TextColorProperty, dynamicResource28.Key);
		label15.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label15.SetValue(Grid.ColumnProperty, 1);
		grid6.Children.Add(label15);
		verticalStackLayout3.Children.Add(grid6);
		grid7.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(new GridLength(20.0)), new ColumnDefinition(GridLength.Star)));
		grid7.SetValue(View.MarginProperty, new Thickness(0.0));
		label16.SetValue(Label.TextProperty, "•");
		label16.SetValue(Label.FontSizeProperty, Device.GetNamedSize(NamedSize.Medium, label16.GetType()));
		dynamicResourceExtension29.Key = "Default80";
		XamlServiceProvider xamlServiceProvider32 = new XamlServiceProvider();
		xamlServiceProvider32.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(205, 41)));
		DynamicResource dynamicResource29 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension29).ProvideValue((IServiceProvider)xamlServiceProvider32);
		((IDynamicResourceHandler)label16).SetDynamicResource(Label.TextColorProperty, dynamicResource29.Key);
		label16.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label16.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label16.SetValue(Grid.ColumnProperty, 0);
		grid7.Children.Add(label16);
		dynamicResourceExtension30.Key = "LBL_INFO_EV_3";
		XamlServiceProvider xamlServiceProvider33 = new XamlServiceProvider();
		xamlServiceProvider33.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(210, 41)));
		DynamicResource dynamicResource30 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension30).ProvideValue((IServiceProvider)xamlServiceProvider33);
		((IDynamicResourceHandler)label17).SetDynamicResource(Label.TextProperty, dynamicResource30.Key);
		label17.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		label17.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension31.Key = "Default80";
		XamlServiceProvider xamlServiceProvider34 = new XamlServiceProvider();
		xamlServiceProvider34.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(213, 41)));
		DynamicResource dynamicResource31 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension31).ProvideValue((IServiceProvider)xamlServiceProvider34);
		((IDynamicResourceHandler)label17).SetDynamicResource(Label.TextColorProperty, dynamicResource31.Key);
		label17.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label17.SetValue(Grid.ColumnProperty, 1);
		grid7.Children.Add(label17);
		verticalStackLayout3.Children.Add(grid7);
		verticalStackLayout4.Children.Add(verticalStackLayout3);
		bindingExtension6.Path = "IsClarification";
		bindingExtension6.TypedBinding = new TypedBinding<GeneralConditionsViewModel, bool>((GeneralConditionsViewModel P_0) => (P_0 != null) ? (P_0.IsClarification, true) : default((bool, bool)), (GeneralConditionsViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsClarification = P_1;
			}
		}, new Tuple<Func<GeneralConditionsViewModel, object>, string>[1]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "IsClarification")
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
		label18.SetBinding(VisualElement.IsVisibleProperty, typedBinding6);
		label18.SetValue(Label.FontSizeProperty, 12.0);
		label18.SetValue(View.MarginProperty, new Thickness(0.0));
		label18.SetValue(Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		label18.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label18.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label18.SetValue(Label.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension32.Key = "Default80";
		XamlServiceProvider xamlServiceProvider35 = new XamlServiceProvider();
		xamlServiceProvider35.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(227, 33)));
		DynamicResource dynamicResource32 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension32).ProvideValue((IServiceProvider)xamlServiceProvider35);
		((IDynamicResourceHandler)label18).SetDynamicResource(Label.TextColorProperty, dynamicResource32.Key);
		span6.SetValue(Span.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension33.Key = "LBTKW";
		XamlServiceProvider xamlServiceProvider36 = new XamlServiceProvider();
		xamlServiceProvider36.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(232, 45)));
		DynamicResource dynamicResource33 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension33).ProvideValue((IServiceProvider)xamlServiceProvider36);
		((IDynamicResourceHandler)span6).SetDynamicResource(Span.TextProperty, dynamicResource33.Key);
		formattedString2.Spans.Add(span6);
		span7.SetValue(Span.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension34.Key = "LBTTC";
		XamlServiceProvider xamlServiceProvider37 = new XamlServiceProvider();
		xamlServiceProvider37.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(235, 45)));
		DynamicResource dynamicResource34 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension34).ProvideValue((IServiceProvider)xamlServiceProvider37);
		((IDynamicResourceHandler)span7).SetDynamicResource(Span.TextProperty, dynamicResource34.Key);
		dynamicResourceExtension35.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider38 = new XamlServiceProvider();
		xamlServiceProvider38.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(236, 45)));
		DynamicResource dynamicResource35 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension35).ProvideValue((IServiceProvider)xamlServiceProvider38);
		((IDynamicResourceHandler)span7).SetDynamicResource(Span.TextColorProperty, dynamicResource35.Key);
		span7.SetValue(Span.TextDecorationsProperty, TextDecorations.Underline);
		formattedString2.Spans.Add(span7);
		span8.SetValue(Span.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension36.Key = "MGTAND";
		XamlServiceProvider xamlServiceProvider39 = new XamlServiceProvider();
		xamlServiceProvider39.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(240, 45)));
		DynamicResource dynamicResource36 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension36).ProvideValue((IServiceProvider)xamlServiceProvider39);
		((IDynamicResourceHandler)span8).SetDynamicResource(Span.TextProperty, dynamicResource36.Key);
		formattedString2.Spans.Add(span8);
		span9.SetValue(Span.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension37.Key = "LBTTPN";
		XamlServiceProvider xamlServiceProvider40 = new XamlServiceProvider();
		xamlServiceProvider40.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(243, 45)));
		DynamicResource dynamicResource37 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension37).ProvideValue((IServiceProvider)xamlServiceProvider40);
		((IDynamicResourceHandler)span9).SetDynamicResource(Span.TextProperty, dynamicResource37.Key);
		dynamicResourceExtension38.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider41 = new XamlServiceProvider();
		xamlServiceProvider41.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(244, 45)));
		DynamicResource dynamicResource38 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension38).ProvideValue((IServiceProvider)xamlServiceProvider41);
		((IDynamicResourceHandler)span9).SetDynamicResource(Span.TextColorProperty, dynamicResource38.Key);
		span9.SetValue(Span.TextDecorationsProperty, TextDecorations.Underline);
		formattedString2.Spans.Add(span9);
		label18.SetValue(Label.FormattedTextProperty, formattedString2);
		bindingExtension7.Path = "NavigateToTermsCommand";
		bindingExtension7.TypedBinding = new TypedBinding<GeneralConditionsViewModel, IAsyncRelayCommand>((GeneralConditionsViewModel P_0) => (P_0 != null) ? (P_0.NavigateToTermsCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<GeneralConditionsViewModel, object>, string>[1]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "NavigateToTermsCommand")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding7);
		label18.GestureRecognizers.Add(tapGestureRecognizer);
		verticalStackLayout4.Children.Add(label18);
		grid8.Children.Add(verticalStackLayout4);
		stackLayout.SetValue(Grid.RowProperty, 1);
		stackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension39.Key = "LBTCC";
		XamlServiceProvider xamlServiceProvider42 = new XamlServiceProvider();
		xamlServiceProvider42.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(259, 36)));
		DynamicResource dynamicResource39 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension39).ProvideValue((IServiceProvider)xamlServiceProvider42);
		((IDynamicResourceHandler)label19).SetDynamicResource(Label.TextProperty, dynamicResource39.Key);
		label19.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension40.Key = "Default60";
		XamlServiceProvider xamlServiceProvider43 = new XamlServiceProvider();
		xamlServiceProvider43.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(261, 36)));
		DynamicResource dynamicResource40 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension40).ProvideValue((IServiceProvider)xamlServiceProvider43);
		((IDynamicResourceHandler)label19).SetDynamicResource(Label.TextColorProperty, dynamicResource40.Key);
		label19.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label19.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		stackLayout.Children.Add(label19);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension41.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider44 = new XamlServiceProvider();
		xamlServiceProvider44.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(266, 37)));
		DynamicResource dynamicResource41 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension41).ProvideValue((IServiceProvider)xamlServiceProvider44);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource41.Key);
		dynamicResourceExtension42.Key = "BNTYC";
		XamlServiceProvider xamlServiceProvider45 = new XamlServiceProvider();
		xamlServiceProvider45.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(267, 37)));
		DynamicResource dynamicResource42 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension42).ProvideValue((IServiceProvider)xamlServiceProvider45);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource42.Key);
		bindingExtension8.Path = "ContinueCommand";
		bindingExtension8.TypedBinding = new TypedBinding<GeneralConditionsViewModel, ICommand>((GeneralConditionsViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((ICommand, bool)), null, new Tuple<Func<GeneralConditionsViewModel, object>, string>[1]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding8);
		button.SetValue(Element.AutomationIdProperty, "BtnContinue-GC");
		stackLayout.Children.Add(button);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension43.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider46 = new XamlServiceProvider();
		xamlServiceProvider46.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(272, 37)));
		DynamicResource dynamicResource43 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension43).ProvideValue((IServiceProvider)xamlServiceProvider46);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource43.Key);
		dynamicResourceExtension44.Key = "BNTNC";
		XamlServiceProvider xamlServiceProvider47 = new XamlServiceProvider();
		xamlServiceProvider47.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(273, 37)));
		DynamicResource dynamicResource44 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension44).ProvideValue((IServiceProvider)xamlServiceProvider47);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource44.Key);
		bindingExtension9.Path = "CancelCommand";
		bindingExtension9.TypedBinding = new TypedBinding<GeneralConditionsViewModel, IAsyncRelayCommand>((GeneralConditionsViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<GeneralConditionsViewModel, object>, string>[1]
		{
			new Tuple<Func<GeneralConditionsViewModel, object>, string>((GeneralConditionsViewModel P_0) => P_0, "CancelCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding9);
		button2.SetValue(Element.AutomationIdProperty, "BtnCancel-GC");
		stackLayout.Children.Add(button2);
		grid8.Children.Add(stackLayout);
		border.SetValue(Border.ContentProperty, grid8);
		grid9.Children.Add(border);
		scrollView.Content = grid9;
		grid10.Children.Add(scrollView);
		generalConditionsPage.SetValue(ContentPage.ContentProperty, grid10);
	}
}
