using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using System.Threading.Tasks;
using Colibri.App.Controls.Converters;
using Colibri.App.Models.Clarifications;
using Colibri.App.ViewModels.Movements.Clarifications;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Converters;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Movements.Clarifications;

[XamlFilePath("Features/Movements/Clarifications/ClarificationResult.xaml")]
public class ClarificationResult : BasePage
{
	private readonly ClarificationResultViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Grid shareContent;

	public ClarificationResult(ClarificationResultViewModel vm)
	{
		InitializeComponent();
		HideNavBar();
		HideTabBar();
		BindingContext = vm;
		_vm = vm;
	}

	public async Task LoadInitialDataAsync(Clarification clarification, bool success, bool backBntIsAllowed = false)
	{
		_vm.OnBackIsAllowed = backBntIsAllowed;
		await _vm.LoadInitialData(clarification, success);
	}

	protected override bool OnBackButtonPressed()
	{
		return true;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("shareContent")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		Colibri.App.Controls.Converters.EnumToBoolConverter value = new Colibri.App.Controls.Converters.EnumToBoolConverter();
		StringToImageSourceConverter value2 = new StringToImageSourceConverter();
		StringToFontAwesomeIconConverter value3 = new StringToFontAwesomeIconConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		FontImageSource fontImageSource = new FontImageSource();
		Image image = new Image();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Label label = new Label();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Span span = new Span();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Span span2 = new Span();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Span span3 = new Span();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Span span4 = new Span();
		string value4 = "\uf0c5";
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Span span5 = new Span();
		FormattedString formattedString = new FormattedString();
		BindingExtension bindingExtension7 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		Label label2 = new Label();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label3 = new Label();
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Label label4 = new Label();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Span span6 = new Span();
		BindingExtension bindingExtension10 = new BindingExtension();
		Span span7 = new Span();
		FormattedString formattedString2 = new FormattedString();
		Label label5 = new Label();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		Label label6 = new Label();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Label label7 = new Label();
		Grid grid = new Grid();
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension();
		TypeOfClarification typeOfClarification = TypeOfClarification.ReplacementDueToTheftOrLoss;
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension28 = new DynamicResourceExtension();
		Span span8 = new Span();
		DynamicResourceExtension dynamicResourceExtension29 = new DynamicResourceExtension();
		Span span9 = new Span();
		BindingExtension bindingExtension12 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension30 = new DynamicResourceExtension();
		Span span10 = new Span();
		DynamicResourceExtension dynamicResourceExtension31 = new DynamicResourceExtension();
		Span span11 = new Span();
		string value5 = "\uf0c5";
		DynamicResourceExtension dynamicResourceExtension32 = new DynamicResourceExtension();
		Span span12 = new Span();
		FormattedString formattedString3 = new FormattedString();
		BindingExtension bindingExtension13 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
		Label label8 = new Label();
		StaticResourceExtension staticResourceExtension5 = new StaticResourceExtension();
		TypeOfClarification typeOfClarification2 = TypeOfClarification.ReplacementDueToTheftOrLoss;
		BindingExtension bindingExtension14 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension33 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension34 = new DynamicResourceExtension();
		Label label9 = new Label();
		Grid grid2 = new Grid();
		StaticResourceExtension staticResourceExtension6 = new StaticResourceExtension();
		BindingExtension bindingExtension15 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension35 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension36 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension37 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension38 = new DynamicResourceExtension();
		Span span13 = new Span();
		DynamicResourceExtension dynamicResourceExtension39 = new DynamicResourceExtension();
		Span span14 = new Span();
		BindingExtension bindingExtension16 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension40 = new DynamicResourceExtension();
		Span span15 = new Span();
		DynamicResourceExtension dynamicResourceExtension41 = new DynamicResourceExtension();
		Span span16 = new Span();
		string value6 = "\uf0c5";
		DynamicResourceExtension dynamicResourceExtension42 = new DynamicResourceExtension();
		Span span17 = new Span();
		FormattedString formattedString4 = new FormattedString();
		BindingExtension bindingExtension17 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer3 = new TapGestureRecognizer();
		Label label10 = new Label();
		DynamicResourceExtension dynamicResourceExtension43 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension44 = new DynamicResourceExtension();
		Label label11 = new Label();
		Grid grid3 = new Grid();
		StackLayout stackLayout = new StackLayout();
		StaticResourceExtension staticResourceExtension7 = new StaticResourceExtension();
		BindingExtension bindingExtension18 = new BindingExtension();
		BindingExtension bindingExtension19 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension45 = new DynamicResourceExtension();
		Label label12 = new Label();
		StackLayout stackLayout2 = new StackLayout();
		StackLayout stackLayout3 = new StackLayout();
		Border border = new Border();
		StackLayout stackLayout4 = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension46 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension47 = new DynamicResourceExtension();
		BindingExtension bindingExtension20 = new BindingExtension();
		Button button = new Button();
		StackLayout stackLayout5 = new StackLayout();
		Grid grid4 = new Grid();
		Border border2 = new Border();
		Grid grid5 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid6 = new Grid();
		ClarificationResult clarificationResult;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(clarificationResult = this) ?? new NameScope());
		NameScope.SetNameScope(clarificationResult, nameScope);
		grid6.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid5.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("shareContent", (object)grid5);
		if (grid5.StyleId == null)
		{
			grid5.StyleId = "shareContent";
		}
		border2.transientNamescope = nameScope;
		grid4.transientNamescope = nameScope;
		stackLayout4.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		image.transientNamescope = nameScope;
		fontImageSource.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		stackLayout3.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		span3.transientNamescope = nameScope;
		span4.transientNamescope = nameScope;
		span5.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		formattedString2.transientNamescope = nameScope;
		span6.transientNamescope = nameScope;
		span7.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		label7.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		formattedString3.transientNamescope = nameScope;
		span8.transientNamescope = nameScope;
		span9.transientNamescope = nameScope;
		span10.transientNamescope = nameScope;
		span11.transientNamescope = nameScope;
		span12.transientNamescope = nameScope;
		tapGestureRecognizer2.transientNamescope = nameScope;
		label9.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		label10.transientNamescope = nameScope;
		formattedString4.transientNamescope = nameScope;
		span13.transientNamescope = nameScope;
		span14.transientNamescope = nameScope;
		span15.transientNamescope = nameScope;
		span16.transientNamescope = nameScope;
		span17.transientNamescope = nameScope;
		tapGestureRecognizer3.transientNamescope = nameScope;
		label11.transientNamescope = nameScope;
		stackLayout2.transientNamescope = nameScope;
		label12.transientNamescope = nameScope;
		stackLayout5.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		shareContent = grid5;
		clarificationResult.Resources = resourceDictionary;
		ICommunityToolkitValueConverter value7 = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("InvertedBoolConverter", value7);
		resourceDictionary.Add("EnumToBoolConverter", value);
		resourceDictionary.Add("stringToImageSourceConverter", value2);
		resourceDictionary.Add("stringToFontAwesomeIconConverter", value3);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)clarificationResult).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		clarificationResult.Resources = resourceDictionary;
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0));
		grid5.SetValue(Grid.RowProperty, 1);
		grid5.SetValue(View.MarginProperty, new Thickness(0.0));
		grid5.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(29, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid5).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		border2.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(33, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)border2).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource3.Key);
		border2.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border2.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border2.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid4.SetValue(View.MarginProperty, new Thickness(0.0));
		grid4.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension4.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(43, 29)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)stackLayout4).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource4.Key);
		stackLayout4.SetValue(Grid.RowProperty, 0);
		stackLayout4.SetValue(View.MarginProperty, new Thickness(0.0, 0.0));
		stackLayout4.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		verticalStackLayout.SetValue(Grid.ColumnProperty, 1);
		verticalStackLayout.SetValue(StackBase.SpacingProperty, 15.0);
		image.SetValue(Grid.RowSpanProperty, 2);
		image.SetValue(Grid.ColumnProperty, 0);
		image.SetValue(VisualElement.MinimumHeightRequestProperty, 40.0);
		image.SetValue(View.MarginProperty, new Thickness(0.0, 15.0, 0.0, 0.0));
		image.SetValue(Element.AutomationIdProperty, "ImgStatus-ClarificationResult");
		fontImageSource.SetValue(FontImageSource.FontFamilyProperty, "FALight");
		staticResourceExtension.Key = "stringToFontAwesomeIconConverter";
		StaticResourceExtension staticResourceExtension8 = new StaticResourceExtension
		{
			Key = "stringToFontAwesomeIconConverter"
		};
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 11];
		array[0] = bindingExtension;
		array[1] = fontImageSource;
		array[2] = image;
		array[3] = verticalStackLayout;
		array[4] = stackLayout4;
		array[5] = grid4;
		array[6] = border2;
		array[7] = grid5;
		array[8] = scrollView;
		array[9] = grid6;
		array[10] = clarificationResult;
		object service;
		xamlServiceProvider5.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[12]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope
		}, clarificationResult));
		xamlServiceProvider5.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider5.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(59, 45)));
		object converter = staticResourceExtension8.ProvideValue(xamlServiceProvider5);
		bindingExtension.Converter = (IValueConverter)converter;
		bindingExtension.Path = "StatusIcon";
		bindingExtension.TypedBinding = new TypedBinding<ClarificationResultViewModel, string>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.StatusIcon, true) : default((string, bool)), (ClarificationResultViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.StatusIcon = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "StatusIcon")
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
		fontImageSource.SetBinding(FontImageSource.GlyphProperty, typedBinding);
		bindingExtension2.Path = "StatusColorIcon";
		bindingExtension2.TypedBinding = new TypedBinding<ClarificationResultViewModel, Color>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.StatusColorIcon, true) : default((Color, bool)), (ClarificationResultViewModel P_0, Color P_1) =>
		{
			if (P_0 != null)
			{
				P_0.StatusColorIcon = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "StatusColorIcon")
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
		fontImageSource.SetBinding(FontImageSource.ColorProperty, typedBinding2);
		fontImageSource.SetValue(FontImageSource.SizeProperty, 36.0);
		image.SetValue(Image.SourceProperty, fontImageSource);
		verticalStackLayout.Children.Add(image);
		bindingExtension3.Path = "StatusDescription";
		bindingExtension3.TypedBinding = new TypedBinding<ClarificationResultViewModel, string>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.StatusDescription, true) : default((string, bool)), (ClarificationResultViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.StatusDescription = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "StatusDescription")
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
		label.SetBinding(Label.TextProperty, typedBinding3);
		dynamicResourceExtension5.Key = "Default60";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(67, 37)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Element.AutomationIdProperty, "LblStatusDesc-ClarificationResult");
		verticalStackLayout.Children.Add(label);
		stackLayout4.Children.Add(verticalStackLayout);
		dynamicResourceExtension6.Key = "Primary10";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(76, 33)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		stackLayout3.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout3.SetValue(View.MarginProperty, new Thickness(0.0));
		bindingExtension4.Path = "Success";
		bindingExtension4.TypedBinding = new TypedBinding<ClarificationResultViewModel, bool>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.Success, true) : default((bool, bool)), (ClarificationResultViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Success = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "Success")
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
		stackLayout.SetBinding(VisualElement.IsVisibleProperty, typedBinding4);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout.SetValue(View.MarginProperty, new Thickness(0.0));
		bindingExtension5.Path = "IsClarification";
		bindingExtension5.TypedBinding = new TypedBinding<ClarificationResultViewModel, bool>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.IsClarification, true) : default((bool, bool)), (ClarificationResultViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsClarification = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "IsClarification")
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
		grid.SetBinding(VisualElement.IsVisibleProperty, typedBinding5);
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Star)));
		label2.SetValue(Grid.RowProperty, 0);
		label2.SetValue(Grid.ColumnSpanProperty, 2);
		label2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension7.Key = "LBTI";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(97, 49)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource7.Key);
		label2.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension8.Key = "Default60";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(99, 49)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label2.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label2.SetValue(Element.AutomationIdProperty, "LblFolio-ClarificationResult");
		dynamicResourceExtension9.Key = "LBTIM";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(104, 64)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextProperty, dynamicResource9.Key);
		span.SetValue(Span.FontSizeProperty, 12.0);
		span.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension10.Key = "Default60";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(107, 63)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextColorProperty, dynamicResource10.Key);
		formattedString.Spans.Add(span);
		span2.SetValue(Span.TextProperty, "[");
		span2.SetValue(Span.FontSizeProperty, 12.0);
		span2.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension11.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(111, 63)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextColorProperty, dynamicResource11.Key);
		formattedString.Spans.Add(span2);
		bindingExtension6.Path = "ClarificationData.Folio";
		bindingExtension6.TypedBinding = new TypedBinding<ClarificationResultViewModel, string>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).Folio, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationResultViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).Folio = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "Folio")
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
		span3.SetBinding(Span.TextProperty, typedBinding6);
		span3.SetValue(Span.FontSizeProperty, 12.0);
		span3.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension12.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(115, 63)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)span3).SetDynamicResource(Span.TextColorProperty, dynamicResource12.Key);
		formattedString.Spans.Add(span3);
		span4.SetValue(Span.TextProperty, "] ");
		span4.SetValue(Span.FontSizeProperty, 12.0);
		span4.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension13.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(119, 63)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)span4).SetDynamicResource(Span.TextColorProperty, dynamicResource13.Key);
		formattedString.Spans.Add(span4);
		span5.SetValue(Span.TextProperty, value4);
		span5.SetValue(Span.FontFamilyProperty, "FASolid");
		dynamicResourceExtension14.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(123, 61)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)span5).SetDynamicResource(Span.TextColorProperty, dynamicResource14.Key);
		span5.SetValue(Span.FontSizeProperty, 16.0);
		formattedString.Spans.Add(span5);
		label2.SetValue(Label.FormattedTextProperty, formattedString);
		bindingExtension7.Path = "CopyCommand";
		bindingExtension7.TypedBinding = new TypedBinding<ClarificationResultViewModel, IAsyncRelayCommand>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.CopyCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "CopyCommand")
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
		label2.GestureRecognizers.Add(tapGestureRecognizer);
		grid.Children.Add(label2);
		label3.SetValue(Grid.RowProperty, 1);
		label3.SetValue(Grid.ColumnSpanProperty, 2);
		label3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		staticResourceExtension2.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension9 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 13];
		array2[0] = bindingExtension8;
		array2[1] = label3;
		array2[2] = grid;
		array2[3] = stackLayout;
		array2[4] = stackLayout3;
		array2[5] = border;
		array2[6] = stackLayout4;
		array2[7] = grid4;
		array2[8] = border2;
		array2[9] = grid5;
		array2[10] = scrollView;
		array2[11] = grid6;
		array2[12] = clarificationResult;
		object service2;
		xamlServiceProvider16.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[14]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope, nameScope
		}, clarificationResult));
		xamlServiceProvider16.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider16.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(136, 49)));
		object converter2 = staticResourceExtension9.ProvideValue(xamlServiceProvider16);
		bindingExtension8.Converter = (IValueConverter)converter2;
		bindingExtension8.ConverterParameter = "UnrecognizedCharge,AtmWithdrawalUnsuccessful,AtmWithdrawalUnrecognized";
		bindingExtension8.Path = "ClarificationData.ClarificationType";
		bindingExtension8.TypedBinding = new TypedBinding<ClarificationResultViewModel, TypeOfClarification>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationResultViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		label3.SetBinding(VisualElement.IsVisibleProperty, typedBinding8);
		dynamicResourceExtension15.Key = "MGTDCS";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(137, 49)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextProperty, dynamicResource15.Key);
		label3.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension16.Key = "Default60";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(139, 49)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label3.SetValue(Element.AutomationIdProperty, "Lbl1-ClarificationResult");
		grid.Children.Add(label3);
		label4.SetValue(Grid.RowProperty, 2);
		label4.SetValue(Grid.ColumnSpanProperty, 2);
		label4.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		staticResourceExtension3.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension10 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 13];
		array3[0] = bindingExtension9;
		array3[1] = label4;
		array3[2] = grid;
		array3[3] = stackLayout;
		array3[4] = stackLayout3;
		array3[5] = border;
		array3[6] = stackLayout4;
		array3[7] = grid4;
		array3[8] = border2;
		array3[9] = grid5;
		array3[10] = scrollView;
		array3[11] = grid6;
		array3[12] = clarificationResult;
		object service3;
		xamlServiceProvider19.Add(typeFromHandle3, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[14]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope, nameScope
		}, clarificationResult));
		xamlServiceProvider19.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider19.Add(typeof(IRootObjectProvider), service3);
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(147, 49)));
		object converter3 = staticResourceExtension10.ProvideValue(xamlServiceProvider19);
		bindingExtension9.Converter = (IValueConverter)converter3;
		bindingExtension9.ConverterParameter = "UnrecognizedCharge,AtmWithdrawalUnsuccessful,AtmWithdrawalUnrecognized";
		bindingExtension9.Path = "ClarificationData.ClarificationType";
		bindingExtension9.TypedBinding = new TypedBinding<ClarificationResultViewModel, TypeOfClarification>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationResultViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		label4.SetBinding(VisualElement.IsVisibleProperty, typedBinding9);
		dynamicResourceExtension17.Key = "LBTCSC2";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(148, 49)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource17.Key);
		label4.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension18.Key = "Default60";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(150, 49)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource18.Key);
		label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label4.SetValue(Element.AutomationIdProperty, "Lbl2-ClarificationResult");
		grid.Children.Add(label4);
		label5.SetValue(Grid.RowProperty, 3);
		label5.SetValue(Grid.ColumnSpanProperty, 2);
		label5.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label5.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension19.Key = "Default60";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(159, 49)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource19.Key);
		label5.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label5.SetValue(Element.AutomationIdProperty, "Lbl3-ClarificationResult");
		dynamicResourceExtension20.Key = "LBTREC";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(164, 63)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)span6).SetDynamicResource(Span.TextProperty, dynamicResource20.Key);
		formattedString2.Spans.Add(span6);
		bindingExtension10.Path = "ResolutionDays";
		bindingExtension10.TypedBinding = new TypedBinding<ClarificationResultViewModel, string>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.ResolutionDays, true) : default((string, bool)), (ClarificationResultViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ResolutionDays = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ResolutionDays")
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
		span7.SetBinding(Span.TextProperty, typedBinding10);
		formattedString2.Spans.Add(span7);
		label5.SetValue(Label.FormattedTextProperty, formattedString2);
		grid.Children.Add(label5);
		label6.SetValue(Grid.RowProperty, 4);
		label6.SetValue(Grid.ColumnSpanProperty, 2);
		label6.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension21.Key = "MGTRA";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(174, 49)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource21.Key);
		label6.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension22.Key = "Default60";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(176, 49)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource22.Key);
		label6.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label6.SetValue(Element.AutomationIdProperty, "Lbl4-ClarificationResult");
		grid.Children.Add(label6);
		label7.SetValue(Grid.RowProperty, 5);
		label7.SetValue(Grid.ColumnSpanProperty, 2);
		label7.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension23.Key = "LBTUCA";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(184, 50)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextProperty, dynamicResource23.Key);
		label7.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension24.Key = "Default60";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(186, 50)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource24.Key);
		label7.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label7.SetValue(Element.AutomationIdProperty, "Lbl5-ClarificationResult");
		grid.Children.Add(label7);
		stackLayout.Children.Add(grid);
		staticResourceExtension4.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension11 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IProvideValueTarget);
		object[] array4 = new object[0 + 12];
		array4[0] = bindingExtension11;
		array4[1] = grid2;
		array4[2] = stackLayout;
		array4[3] = stackLayout3;
		array4[4] = border;
		array4[5] = stackLayout4;
		array4[6] = grid4;
		array4[7] = border2;
		array4[8] = grid5;
		array4[9] = scrollView;
		array4[10] = grid6;
		array4[11] = clarificationResult;
		object service4;
		xamlServiceProvider28.Add(typeFromHandle4, service4 = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, clarificationResult));
		xamlServiceProvider28.Add(typeof(IReferenceProvider), service4);
		xamlServiceProvider28.Add(typeof(IRootObjectProvider), service4);
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(191, 47)));
		object converter4 = staticResourceExtension11.ProvideValue(xamlServiceProvider28);
		bindingExtension11.Converter = (IValueConverter)converter4;
		bindingExtension11.ConverterParameter = typeOfClarification;
		bindingExtension11.Path = "ClarificationData.ClarificationType";
		bindingExtension11.TypedBinding = new TypedBinding<ClarificationResultViewModel, TypeOfClarification>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationResultViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		grid2.SetBinding(VisualElement.IsVisibleProperty, typedBinding11);
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Star)));
		label8.SetValue(Grid.RowProperty, 0);
		label8.SetValue(Grid.ColumnSpanProperty, 2);
		label8.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension25.Key = "LBTI";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(199, 49)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider29);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextProperty, dynamicResource25.Key);
		label8.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension26.Key = "Default60";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(201, 49)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider30);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource26.Key);
		label8.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label8.SetValue(Element.AutomationIdProperty, "LblFolio-ClarificationResult");
		dynamicResourceExtension27.Key = "LBTIM";
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(206, 63)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider31);
		((IDynamicResourceHandler)span8).SetDynamicResource(Span.TextProperty, dynamicResource27.Key);
		span8.SetValue(Span.FontSizeProperty, 12.0);
		span8.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension28.Key = "Default60";
		XamlServiceProvider xamlServiceProvider32 = new XamlServiceProvider();
		xamlServiceProvider32.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(209, 63)));
		DynamicResource dynamicResource28 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider32);
		((IDynamicResourceHandler)span8).SetDynamicResource(Span.TextColorProperty, dynamicResource28.Key);
		formattedString3.Spans.Add(span8);
		span9.SetValue(Span.TextProperty, "[");
		span9.SetValue(Span.FontSizeProperty, 12.0);
		span9.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension29.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider33 = new XamlServiceProvider();
		xamlServiceProvider33.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(213, 63)));
		DynamicResource dynamicResource29 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension29).ProvideValue((IServiceProvider)xamlServiceProvider33);
		((IDynamicResourceHandler)span9).SetDynamicResource(Span.TextColorProperty, dynamicResource29.Key);
		formattedString3.Spans.Add(span9);
		bindingExtension12.Path = "ClarificationData.Folio";
		bindingExtension12.TypedBinding = new TypedBinding<ClarificationResultViewModel, string>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).Folio, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationResultViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).Folio = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "Folio")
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
		span10.SetBinding(Span.TextProperty, typedBinding12);
		span10.SetValue(Span.FontSizeProperty, 12.0);
		span10.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension30.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider34 = new XamlServiceProvider();
		xamlServiceProvider34.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(217, 63)));
		DynamicResource dynamicResource30 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension30).ProvideValue((IServiceProvider)xamlServiceProvider34);
		((IDynamicResourceHandler)span10).SetDynamicResource(Span.TextColorProperty, dynamicResource30.Key);
		formattedString3.Spans.Add(span10);
		span11.SetValue(Span.TextProperty, "] ");
		span11.SetValue(Span.FontSizeProperty, 12.0);
		span11.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension31.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider35 = new XamlServiceProvider();
		xamlServiceProvider35.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(221, 63)));
		DynamicResource dynamicResource31 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension31).ProvideValue((IServiceProvider)xamlServiceProvider35);
		((IDynamicResourceHandler)span11).SetDynamicResource(Span.TextColorProperty, dynamicResource31.Key);
		formattedString3.Spans.Add(span11);
		span12.SetValue(Span.TextProperty, value5);
		span12.SetValue(Span.FontFamilyProperty, "FASolid");
		dynamicResourceExtension32.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider36 = new XamlServiceProvider();
		xamlServiceProvider36.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(225, 61)));
		DynamicResource dynamicResource32 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension32).ProvideValue((IServiceProvider)xamlServiceProvider36);
		((IDynamicResourceHandler)span12).SetDynamicResource(Span.TextColorProperty, dynamicResource32.Key);
		span12.SetValue(Span.FontSizeProperty, 16.0);
		formattedString3.Spans.Add(span12);
		label8.SetValue(Label.FormattedTextProperty, formattedString3);
		bindingExtension13.Path = "CopyCommand";
		bindingExtension13.TypedBinding = new TypedBinding<ClarificationResultViewModel, IAsyncRelayCommand>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.CopyCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "CopyCommand")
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
		label8.GestureRecognizers.Add(tapGestureRecognizer2);
		grid2.Children.Add(label8);
		label9.SetValue(Grid.RowProperty, 1);
		label9.SetValue(Grid.ColumnSpanProperty, 2);
		label9.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		staticResourceExtension5.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension12 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider37 = new XamlServiceProvider();
		Type? typeFromHandle5 = typeof(IProvideValueTarget);
		object[] array5 = new object[0 + 13];
		array5[0] = bindingExtension14;
		array5[1] = label9;
		array5[2] = grid2;
		array5[3] = stackLayout;
		array5[4] = stackLayout3;
		array5[5] = border;
		array5[6] = stackLayout4;
		array5[7] = grid4;
		array5[8] = border2;
		array5[9] = grid5;
		array5[10] = scrollView;
		array5[11] = grid6;
		array5[12] = clarificationResult;
		object service5;
		xamlServiceProvider37.Add(typeFromHandle5, service5 = new SimpleValueTargetProvider(array5, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[14]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope, nameScope
		}, clarificationResult));
		xamlServiceProvider37.Add(typeof(IReferenceProvider), service5);
		xamlServiceProvider37.Add(typeof(IRootObjectProvider), service5);
		xamlServiceProvider37.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(238, 49)));
		object converter5 = staticResourceExtension12.ProvideValue(xamlServiceProvider37);
		bindingExtension14.Converter = (IValueConverter)converter5;
		bindingExtension14.ConverterParameter = typeOfClarification2;
		bindingExtension14.Path = "ClarificationData.ClarificationType";
		bindingExtension14.TypedBinding = new TypedBinding<ClarificationResultViewModel, TypeOfClarification>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationResultViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		label9.SetBinding(VisualElement.IsVisibleProperty, typedBinding14);
		dynamicResourceExtension33.Key = "LBTCSC2";
		XamlServiceProvider xamlServiceProvider38 = new XamlServiceProvider();
		xamlServiceProvider38.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(239, 49)));
		DynamicResource dynamicResource33 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension33).ProvideValue((IServiceProvider)xamlServiceProvider38);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextProperty, dynamicResource33.Key);
		label9.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension34.Key = "Default60";
		XamlServiceProvider xamlServiceProvider39 = new XamlServiceProvider();
		xamlServiceProvider39.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(241, 49)));
		DynamicResource dynamicResource34 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension34).ProvideValue((IServiceProvider)xamlServiceProvider39);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource34.Key);
		label9.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label9.SetValue(Element.AutomationIdProperty, "Lbl1-ClarificationResult");
		grid2.Children.Add(label9);
		stackLayout.Children.Add(grid2);
		staticResourceExtension6.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension13 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider40 = new XamlServiceProvider();
		Type? typeFromHandle6 = typeof(IProvideValueTarget);
		object[] array6 = new object[0 + 12];
		array6[0] = bindingExtension15;
		array6[1] = grid3;
		array6[2] = stackLayout;
		array6[3] = stackLayout3;
		array6[4] = border;
		array6[5] = stackLayout4;
		array6[6] = grid4;
		array6[7] = border2;
		array6[8] = grid5;
		array6[9] = scrollView;
		array6[10] = grid6;
		array6[11] = clarificationResult;
		object service6;
		xamlServiceProvider40.Add(typeFromHandle6, service6 = new SimpleValueTargetProvider(array6, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope, nameScope
		}, clarificationResult));
		xamlServiceProvider40.Add(typeof(IReferenceProvider), service6);
		xamlServiceProvider40.Add(typeof(IRootObjectProvider), service6);
		xamlServiceProvider40.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(246, 47)));
		object converter6 = staticResourceExtension13.ProvideValue(xamlServiceProvider40);
		bindingExtension15.Converter = (IValueConverter)converter6;
		bindingExtension15.ConverterParameter = "ExpenseVerification";
		bindingExtension15.Path = "ClarificationData.ClarificationType";
		bindingExtension15.TypedBinding = new TypedBinding<ClarificationResultViewModel, TypeOfClarification>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationResultViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		grid3.SetBinding(VisualElement.IsVisibleProperty, typedBinding15);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Star)));
		label10.SetValue(Grid.RowProperty, 0);
		label10.SetValue(Grid.ColumnSpanProperty, 2);
		label10.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension35.Key = "LBTI";
		XamlServiceProvider xamlServiceProvider41 = new XamlServiceProvider();
		xamlServiceProvider41.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(254, 49)));
		DynamicResource dynamicResource35 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension35).ProvideValue((IServiceProvider)xamlServiceProvider41);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextProperty, dynamicResource35.Key);
		label10.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension36.Key = "Default60";
		XamlServiceProvider xamlServiceProvider42 = new XamlServiceProvider();
		xamlServiceProvider42.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(256, 49)));
		DynamicResource dynamicResource36 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension36).ProvideValue((IServiceProvider)xamlServiceProvider42);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource36.Key);
		label10.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label10.SetValue(Element.AutomationIdProperty, "LblFolio-ClarificationResult");
		dynamicResourceExtension37.Key = "LBTIM";
		XamlServiceProvider xamlServiceProvider43 = new XamlServiceProvider();
		xamlServiceProvider43.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(262, 61)));
		DynamicResource dynamicResource37 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension37).ProvideValue((IServiceProvider)xamlServiceProvider43);
		((IDynamicResourceHandler)span13).SetDynamicResource(Span.TextProperty, dynamicResource37.Key);
		span13.SetValue(Span.FontSizeProperty, 14.0);
		span13.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension38.Key = "Default60";
		XamlServiceProvider xamlServiceProvider44 = new XamlServiceProvider();
		xamlServiceProvider44.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(265, 61)));
		DynamicResource dynamicResource38 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension38).ProvideValue((IServiceProvider)xamlServiceProvider44);
		((IDynamicResourceHandler)span13).SetDynamicResource(Span.TextColorProperty, dynamicResource38.Key);
		formattedString4.Spans.Add(span13);
		span14.SetValue(Span.TextProperty, "[");
		span14.SetValue(Span.FontSizeProperty, 14.0);
		span14.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension39.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider45 = new XamlServiceProvider();
		xamlServiceProvider45.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(270, 61)));
		DynamicResource dynamicResource39 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension39).ProvideValue((IServiceProvider)xamlServiceProvider45);
		((IDynamicResourceHandler)span14).SetDynamicResource(Span.TextColorProperty, dynamicResource39.Key);
		formattedString4.Spans.Add(span14);
		bindingExtension16.Path = "ClarificationData.Folio";
		bindingExtension16.TypedBinding = new TypedBinding<ClarificationResultViewModel, string>((ClarificationResultViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					return (((Clarification)obj).Folio, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationResultViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ClarificationResultViewModel)obj).ClarificationData;
				if (obj != null)
				{
					((Clarification)obj).Folio = P_1;
				}
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0.ClarificationData, "Folio")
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
		span15.SetBinding(Span.TextProperty, typedBinding16);
		span15.SetValue(Span.FontSizeProperty, 14.0);
		span15.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension40.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider46 = new XamlServiceProvider();
		xamlServiceProvider46.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(275, 61)));
		DynamicResource dynamicResource40 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension40).ProvideValue((IServiceProvider)xamlServiceProvider46);
		((IDynamicResourceHandler)span15).SetDynamicResource(Span.TextColorProperty, dynamicResource40.Key);
		formattedString4.Spans.Add(span15);
		span16.SetValue(Span.TextProperty, "] ");
		span16.SetValue(Span.FontSizeProperty, 14.0);
		span16.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension41.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider47 = new XamlServiceProvider();
		xamlServiceProvider47.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(280, 61)));
		DynamicResource dynamicResource41 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension41).ProvideValue((IServiceProvider)xamlServiceProvider47);
		((IDynamicResourceHandler)span16).SetDynamicResource(Span.TextColorProperty, dynamicResource41.Key);
		formattedString4.Spans.Add(span16);
		span17.SetValue(Span.TextProperty, value6);
		span17.SetValue(Span.FontFamilyProperty, "FASolid");
		dynamicResourceExtension42.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider48 = new XamlServiceProvider();
		xamlServiceProvider48.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(284, 61)));
		DynamicResource dynamicResource42 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension42).ProvideValue((IServiceProvider)xamlServiceProvider48);
		((IDynamicResourceHandler)span17).SetDynamicResource(Span.TextColorProperty, dynamicResource42.Key);
		span17.SetValue(Span.FontSizeProperty, 16.0);
		formattedString4.Spans.Add(span17);
		label10.SetValue(Label.FormattedTextProperty, formattedString4);
		bindingExtension17.Path = "CopyCommand";
		bindingExtension17.TypedBinding = new TypedBinding<ClarificationResultViewModel, IAsyncRelayCommand>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.CopyCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "CopyCommand")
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
		tapGestureRecognizer3.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding17);
		label10.GestureRecognizers.Add(tapGestureRecognizer3);
		grid3.Children.Add(label10);
		label11.SetValue(Grid.RowProperty, 1);
		label11.SetValue(Grid.ColumnSpanProperty, 2);
		label11.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension43.Key = "LBL_OK_EV_1";
		XamlServiceProvider xamlServiceProvider49 = new XamlServiceProvider();
		xamlServiceProvider49.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(297, 49)));
		DynamicResource dynamicResource43 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension43).ProvideValue((IServiceProvider)xamlServiceProvider49);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextProperty, dynamicResource43.Key);
		label11.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension44.Key = "Default60";
		XamlServiceProvider xamlServiceProvider50 = new XamlServiceProvider();
		xamlServiceProvider50.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(299, 49)));
		DynamicResource dynamicResource44 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension44).ProvideValue((IServiceProvider)xamlServiceProvider50);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextColorProperty, dynamicResource44.Key);
		label11.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label11.SetValue(Element.AutomationIdProperty, "Lbl1-ClarificationResult");
		grid3.Children.Add(label11);
		stackLayout.Children.Add(grid3);
		stackLayout3.Children.Add(stackLayout);
		staticResourceExtension7.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension14 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider51 = new XamlServiceProvider();
		Type? typeFromHandle7 = typeof(IProvideValueTarget);
		object[] array7 = new object[0 + 11];
		array7[0] = bindingExtension18;
		array7[1] = stackLayout2;
		array7[2] = stackLayout3;
		array7[3] = border;
		array7[4] = stackLayout4;
		array7[5] = grid4;
		array7[6] = border2;
		array7[7] = grid5;
		array7[8] = scrollView;
		array7[9] = grid6;
		array7[10] = clarificationResult;
		object service7;
		xamlServiceProvider51.Add(typeFromHandle7, service7 = new SimpleValueTargetProvider(array7, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[12]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope
		}, clarificationResult));
		xamlServiceProvider51.Add(typeof(IReferenceProvider), service7);
		xamlServiceProvider51.Add(typeof(IRootObjectProvider), service7);
		xamlServiceProvider51.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(306, 41)));
		object converter7 = staticResourceExtension14.ProvideValue(xamlServiceProvider51);
		bindingExtension18.Converter = (IValueConverter)converter7;
		bindingExtension18.Path = "Success";
		bindingExtension18.TypedBinding = new TypedBinding<ClarificationResultViewModel, bool>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.Success, true) : default((bool, bool)), (ClarificationResultViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Success = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "Success")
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
		stackLayout2.SetBinding(VisualElement.IsVisibleProperty, typedBinding18);
		label12.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		bindingExtension19.Path = "Message";
		bindingExtension19.TypedBinding = new TypedBinding<ClarificationResultViewModel, string>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.Message, true) : default((string, bool)), (ClarificationResultViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Message = P_1;
			}
		}, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "Message")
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
		label12.SetBinding(Label.TextProperty, typedBinding19);
		dynamicResourceExtension45.Key = "Default60";
		XamlServiceProvider xamlServiceProvider52 = new XamlServiceProvider();
		xamlServiceProvider52.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(310, 45)));
		DynamicResource dynamicResource45 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension45).ProvideValue((IServiceProvider)xamlServiceProvider52);
		((IDynamicResourceHandler)label12).SetDynamicResource(Label.TextColorProperty, dynamicResource45.Key);
		label12.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label12.SetValue(Label.FontSizeProperty, 12.0);
		label12.SetValue(Element.AutomationIdProperty, "LblMessageError-ClarificationResult");
		stackLayout2.Children.Add(label12);
		stackLayout3.Children.Add(stackLayout2);
		border.SetValue(Border.ContentProperty, stackLayout3);
		stackLayout4.Children.Add(border);
		grid4.Children.Add(stackLayout4);
		stackLayout5.SetValue(Grid.RowProperty, 1);
		stackLayout5.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout5.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension46.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider53 = new XamlServiceProvider();
		xamlServiceProvider53.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(326, 35)));
		DynamicResource dynamicResource46 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension46).ProvideValue((IServiceProvider)xamlServiceProvider53);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource46.Key);
		dynamicResourceExtension47.Key = "MGTU";
		XamlServiceProvider xamlServiceProvider54 = new XamlServiceProvider();
		xamlServiceProvider54.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(327, 35)));
		DynamicResource dynamicResource47 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension47).ProvideValue((IServiceProvider)xamlServiceProvider54);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource47.Key);
		bindingExtension20.Path = "FinalizeCommand";
		bindingExtension20.TypedBinding = new TypedBinding<ClarificationResultViewModel, IAsyncRelayCommand>((ClarificationResultViewModel P_0) => (P_0 != null) ? (P_0.FinalizeCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ClarificationResultViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationResultViewModel, object>, string>((ClarificationResultViewModel P_0) => P_0, "FinalizeCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding20);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnFinalized-ClarificationResult");
		stackLayout5.Children.Add(button);
		grid4.Children.Add(stackLayout5);
		border2.SetValue(Border.ContentProperty, grid4);
		grid5.Children.Add(border2);
		scrollView.Content = grid5;
		grid6.Children.Add(scrollView);
		clarificationResult.SetValue(ContentPage.ContentProperty, grid6);
	}
}
