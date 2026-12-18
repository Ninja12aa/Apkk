using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Behaviors;
using Colibri.App.Controls.Converters;
using Colibri.App.Controls.DataTemplates;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Movements.Clarifications;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Behaviors;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Converters;

namespace Colibri.App.Features.Movements.Clarifications;

[XamlFilePath("Features/Movements/Clarifications/ClarificationDetail.xaml")]
public class ClarificationDetail : BasePage
{
	private readonly ClarificationDetailViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Grid shareContent;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry amountEntry;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry cardNumber;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Editor reasonEditor;

	public ClarificationDetail(ClarificationDetailViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
		_vm = vm;
	}

	public void LoadInitialData(Clarification clarification, Account account)
	{
		_vm.LoadInitialData(clarification, account);
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("shareContent")]
	[MemberNotNull("amountEntry")]
	[MemberNotNull("cardNumber")]
	[MemberNotNull("reasonEditor")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		EnumToBoolConverter value = new EnumToBoolConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label2 = new Label();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Span span = new Span();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Span span2 = new Span();
		FormattedString formattedString = new FormattedString();
		Label label3 = new Label();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Label label4 = new Label();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Label label5 = new Label();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		Label label6 = new Label();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Label label7 = new Label();
		VerticalStackLayout verticalStackLayout3 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Label label8 = new Label();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		Label label9 = new Label();
		VerticalStackLayout verticalStackLayout4 = new VerticalStackLayout();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		TypeOfClarification typeOfClarification = TypeOfClarification.DuplicateCharge;
		BindingExtension bindingExtension5 = new BindingExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		CustomDetailCellWithActions customDetailCellWithActions = new CustomDetailCellWithActions();
		VerticalStackLayout verticalStackLayout5 = new VerticalStackLayout();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		TypeOfClarification typeOfClarification2 = TypeOfClarification.WrongCharge;
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		Label label10 = new Label();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Label label11 = new Label();
		BindingExtension bindingExtension12 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		ReferenceExtension referenceExtension = new ReferenceExtension();
		AmountValidationBehavior amountValidationBehavior = new AmountValidationBehavior();
		Entry entry = new Entry();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		Label label12 = new Label();
		Grid grid = new Grid();
		VerticalStackLayout verticalStackLayout6 = new VerticalStackLayout();
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension28 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension29 = new DynamicResourceExtension();
		Label label13 = new Label();
		BindingExtension bindingExtension14 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension30 = new DynamicResourceExtension();
		CardNumberFormattingBehavior cardNumberFormattingBehavior = new CardNumberFormattingBehavior();
		MaxLengthBehavior maxLengthBehavior = new MaxLengthBehavior();
		Entry entry2 = new Entry();
		VerticalStackLayout verticalStackLayout7 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension31 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension32 = new DynamicResourceExtension();
		Label label14 = new Label();
		BindingExtension bindingExtension15 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension33 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension34 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension35 = new DynamicResourceExtension();
		Editor editor = new Editor();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension36 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension37 = new DynamicResourceExtension();
		BindingExtension bindingExtension16 = new BindingExtension();
		Button button = new Button();
		StackLayout stackLayout2 = new StackLayout();
		Grid grid2 = new Grid();
		Border border = new Border();
		Grid grid3 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid4 = new Grid();
		ClarificationDetail clarificationDetail;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(clarificationDetail = this) ?? new NameScope());
		NameScope.SetNameScope(clarificationDetail, nameScope);
		grid4.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("shareContent", (object)grid3);
		if (grid3.StyleId == null)
		{
			grid3.StyleId = "shareContent";
		}
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		verticalStackLayout2.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		verticalStackLayout3.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		label7.transientNamescope = nameScope;
		verticalStackLayout4.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		label9.transientNamescope = nameScope;
		verticalStackLayout5.transientNamescope = nameScope;
		customDetailCellWithActions.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		verticalStackLayout6.transientNamescope = nameScope;
		label10.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label11.transientNamescope = nameScope;
		entry.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("amountEntry", (object)entry);
		if (entry.StyleId == null)
		{
			entry.StyleId = "amountEntry";
		}
		label12.transientNamescope = nameScope;
		verticalStackLayout7.transientNamescope = nameScope;
		label13.transientNamescope = nameScope;
		entry2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("cardNumber", (object)entry2);
		if (entry2.StyleId == null)
		{
			entry2.StyleId = "cardNumber";
		}
		label14.transientNamescope = nameScope;
		editor.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("reasonEditor", (object)editor);
		if (editor.StyleId == null)
		{
			editor.StyleId = "reasonEditor";
		}
		stackLayout2.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		shareContent = grid3;
		amountEntry = entry;
		cardNumber = entry2;
		reasonEditor = editor;
		clarificationDetail.Resources = resourceDictionary;
		resourceDictionary.Add("EnumToBoolConverter", value);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)clarificationDetail).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		clarificationDetail.Resources = resourceDictionary;
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid4.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(29, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid3).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "LBTDOC";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(32, 20)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(35, 20)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-TransferC2C");
		grid3.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension5.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(43, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource5.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid2.SetValue(View.MarginProperty, new Thickness(0.0));
		grid2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(53, 29)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)stackLayout).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		stackLayout.SetValue(Grid.RowProperty, 0);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		verticalStackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension7.Key = "LBTA";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(60, 37)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource7.Key);
		label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension8.Key = "Default100";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(62, 37)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label2.SetValue(Label.FontSizeProperty, 12.0);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout.Children.Add(label2);
		label3.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension9.Key = "Default80";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(69, 37)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
		label3.SetValue(Label.FontSizeProperty, 16.0);
		label3.SetValue(View.MarginProperty, new Thickness(0.0));
		label3.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension.Path = "ClarificationData.Movement.BalanceFmt";
		bindingExtension.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						return (((Movement)obj2).BalanceFmt, true);
					}
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						((Movement)obj2).BalanceFmt = P_1;
					}
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[3]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "Movement"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData.Movement, "BalanceFmt")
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
		span.SetBinding(Span.TextProperty, typedBinding);
		dynamicResourceExtension10.Key = "Default80";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(78, 49)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextColorProperty, dynamicResource10.Key);
		span.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span);
		dynamicResourceExtension11.Key = "MGTCMXS";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(81, 49)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextProperty, dynamicResource11.Key);
		dynamicResourceExtension12.Key = "Default80";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(82, 49)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextColorProperty, dynamicResource12.Key);
		span2.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span2);
		label3.SetValue(Label.FormattedTextProperty, formattedString);
		verticalStackLayout.Children.Add(label3);
		stackLayout.Children.Add(verticalStackLayout);
		verticalStackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension13.Key = "LBTDOT";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(92, 37)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource13.Key);
		label4.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension14.Key = "Default100";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(94, 37)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
		label4.SetValue(Label.FontSizeProperty, 12.0);
		label4.SetValue(View.MarginProperty, new Thickness(0.0));
		label4.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout2.Children.Add(label4);
		bindingExtension2.Path = "ClarificationData.Movement.Date";
		bindingExtension2.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						return (((Movement)obj2).Date, true);
					}
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						((Movement)obj2).Date = P_1;
					}
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[3]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "Movement"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData.Movement, "Date")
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
		label5.SetBinding(Label.TextProperty, typedBinding2);
		label5.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label5.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension15.Key = "Default80";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(103, 37)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource15.Key);
		label5.SetValue(Label.FontSizeProperty, 16.0);
		label5.SetValue(View.MarginProperty, new Thickness(0.0));
		label5.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label5.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout2.Children.Add(label5);
		stackLayout.Children.Add(verticalStackLayout2);
		verticalStackLayout3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension16.Key = "LBTAT";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(113, 37)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource16.Key);
		label6.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension17.Key = "Default100";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(115, 37)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource17.Key);
		label6.SetValue(Label.FontSizeProperty, 12.0);
		label6.SetValue(View.MarginProperty, new Thickness(0.0));
		label6.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout3.Children.Add(label6);
		bindingExtension3.Path = "ClarificationData.Movement.AutorizationNumber";
		bindingExtension3.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						return (((Movement)obj2).AutorizationNumber, true);
					}
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						((Movement)obj2).AutorizationNumber = P_1;
					}
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[3]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "Movement"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData.Movement, "AutorizationNumber")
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
		label7.SetBinding(Label.TextProperty, typedBinding3);
		label7.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label7.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension18.Key = "Default80";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(124, 37)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource18.Key);
		label7.SetValue(Label.FontSizeProperty, 16.0);
		label7.SetValue(View.MarginProperty, new Thickness(0.0));
		label7.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label7.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout3.Children.Add(label7);
		stackLayout.Children.Add(verticalStackLayout3);
		verticalStackLayout4.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension19.Key = "LBTNOM";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(134, 37)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextProperty, dynamicResource19.Key);
		label8.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension20.Key = "Default100";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(136, 37)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
		label8.SetValue(Label.FontSizeProperty, 12.0);
		label8.SetValue(View.MarginProperty, new Thickness(0.0));
		label8.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout4.Children.Add(label8);
		bindingExtension4.Path = "ClarificationData.Movement.Description";
		bindingExtension4.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						return (((Movement)obj2).Description, true);
					}
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					obj2 = ((Clarification)obj2).Movement;
					if (obj2 != null)
					{
						((Movement)obj2).Description = P_1;
					}
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[3]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "Movement"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData.Movement, "Description")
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
		label9.SetBinding(Label.TextProperty, typedBinding4);
		label9.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label9.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension21.Key = "Default80";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(145, 37)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource21.Key);
		label9.SetValue(Label.FontSizeProperty, 16.0);
		label9.SetValue(View.MarginProperty, new Thickness(0.0));
		label9.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label9.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout4.Children.Add(label9);
		stackLayout.Children.Add(verticalStackLayout4);
		verticalStackLayout5.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		staticResourceExtension.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 9];
		array[0] = bindingExtension5;
		array[1] = verticalStackLayout5;
		array[2] = stackLayout;
		array[3] = grid2;
		array[4] = border;
		array[5] = grid3;
		array[6] = scrollView;
		array[7] = grid4;
		array[8] = clarificationDetail;
		object service;
		xamlServiceProvider22.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, clarificationDetail));
		xamlServiceProvider22.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider22.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(154, 33)));
		object converter = staticResourceExtension4.ProvideValue(xamlServiceProvider22);
		bindingExtension5.Converter = (IValueConverter)converter;
		bindingExtension5.ConverterParameter = typeOfClarification;
		bindingExtension5.Path = "ClarificationData.ClarificationType";
		bindingExtension5.TypedBinding = new TypedBinding<ClarificationDetailViewModel, TypeOfClarification>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					return (((Clarification)obj2).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationDetailViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					((Clarification)obj2).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		verticalStackLayout5.SetBinding(VisualElement.IsVisibleProperty, typedBinding5);
		bindingExtension6.Path = "DuplicateChargeItem.Text";
		bindingExtension6.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Text, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					((ActionItem)obj2).Text = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "DuplicateChargeItem"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.DuplicateChargeItem, "Text")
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
		customDetailCellWithActions.SetBinding(CustomDetailCellWithActions.TextProperty, typedBinding6);
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.TitleFontAttributesProperty, FontAttributes.None);
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.TitleTextColorProperty, "Default100");
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.TitleFontSizeProperty, 12.0);
		bindingExtension7.Path = "DuplicateChargeItem.Detail";
		bindingExtension7.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Detail, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					((ActionItem)obj2).Detail = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "DuplicateChargeItem"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.DuplicateChargeItem, "Detail")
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
		customDetailCellWithActions.SetBinding(CustomDetailCellWithActions.DetailProperty, typedBinding7);
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.DetailFontAttributesProperty, FontAttributes.Bold);
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.DetailTextColorProperty, "Default100");
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.DetailFontSizeProperty, 16.0);
		bindingExtension8.Path = "DuplicateChargeItem.ImageRight";
		bindingExtension8.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).ImageRight, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					((ActionItem)obj2).ImageRight = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "DuplicateChargeItem"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.DuplicateChargeItem, "ImageRight")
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
		customDetailCellWithActions.SetBinding(CustomDetailCellWithActions.ImageRightProperty, typedBinding8);
		customDetailCellWithActions.SetValue(View.MarginProperty, new Thickness(0.0, -10.0, 0.0, 0.0));
		customDetailCellWithActions.SetValue(Element.AutomationIdProperty, "DuplicateCharge-ClarificationDetail");
		tapGestureRecognizer.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
		bindingExtension9.Path = "DuplicateChargeItem.Command";
		bindingExtension9.TypedBinding = new TypedBinding<ClarificationDetailViewModel, ICommand>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Command, true);
				}
			}
			return ((ICommand, bool))default;
		}, (ClarificationDetailViewModel P_0, ICommand P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).DuplicateChargeItem;
				if (obj2 != null)
				{
					((ActionItem)obj2).Command = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "DuplicateChargeItem"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.DuplicateChargeItem, "Command")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding9);
		bindingExtension10.Path = ".";
		bindingExtension10.TypedBinding = new TypedBinding<ClarificationDetailViewModel, ClarificationDetailViewModel>((ClarificationDetailViewModel P_0) => (P_0, true), null, null);
		bindingExtension10.TypedBinding.Mode = bindingExtension10.Mode;
		bindingExtension10.TypedBinding.Converter = bindingExtension10.Converter;
		bindingExtension10.TypedBinding.ConverterParameter = bindingExtension10.ConverterParameter;
		bindingExtension10.TypedBinding.StringFormat = bindingExtension10.StringFormat;
		bindingExtension10.TypedBinding.Source = bindingExtension10.Source;
		bindingExtension10.TypedBinding.UpdateSourceEventName = bindingExtension10.UpdateSourceEventName;
		bindingExtension10.TypedBinding.FallbackValue = bindingExtension10.FallbackValue;
		bindingExtension10.TypedBinding.TargetNullValue = bindingExtension10.TargetNullValue;
		BindingBase typedBinding10 = bindingExtension10.TypedBinding;
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding10);
		customDetailCellWithActions.GestureRecognizers.Add(tapGestureRecognizer);
		verticalStackLayout5.Children.Add(customDetailCellWithActions);
		stackLayout.Children.Add(verticalStackLayout5);
		verticalStackLayout6.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		staticResourceExtension2.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension5 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 9];
		array2[0] = bindingExtension11;
		array2[1] = verticalStackLayout6;
		array2[2] = stackLayout;
		array2[3] = grid2;
		array2[4] = border;
		array2[5] = grid3;
		array2[6] = scrollView;
		array2[7] = grid4;
		array2[8] = clarificationDetail;
		object service2;
		xamlServiceProvider23.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, clarificationDetail));
		xamlServiceProvider23.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider23.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(179, 33)));
		object converter2 = staticResourceExtension5.ProvideValue(xamlServiceProvider23);
		bindingExtension11.Converter = (IValueConverter)converter2;
		bindingExtension11.ConverterParameter = typeOfClarification2;
		bindingExtension11.Path = "ClarificationData.ClarificationType";
		bindingExtension11.TypedBinding = new TypedBinding<ClarificationDetailViewModel, TypeOfClarification>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					return (((Clarification)obj2).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationDetailViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					((Clarification)obj2).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		verticalStackLayout6.SetBinding(VisualElement.IsVisibleProperty, typedBinding11);
		dynamicResourceExtension22.Key = "LBTAM";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(182, 37)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextProperty, dynamicResource22.Key);
		label10.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension23.Key = "Default100";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(184, 37)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource23.Key);
		label10.SetValue(Label.FontSizeProperty, 12.0);
		label10.SetValue(View.MarginProperty, new Thickness(0.0));
		label10.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout6.Children.Add(label10);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		label11.SetValue(Grid.ColumnProperty, 0);
		label11.SetValue(Label.TextProperty, "$ ");
		label11.SetValue(Label.FontSizeProperty, 16.0);
		label11.SetValue(View.MarginProperty, new Thickness(0.0));
		label11.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label11.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label11.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label11.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		dynamicResourceExtension24.Key = "Default80";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(200, 41)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextColorProperty, dynamicResource24.Key);
		label11.SetValue(Element.AutomationIdProperty, "LblAmount-ClarificationDetail");
		grid.Children.Add(label11);
		entry.SetValue(Grid.ColumnProperty, 1);
		bindingExtension12.Path = "Amount";
		bindingExtension12.TypedBinding = new TypedBinding<ClarificationDetailViewModel, decimal>((ClarificationDetailViewModel P_0) => (P_0 != null) ? (P_0.Amount, true) : default((decimal, bool)), (ClarificationDetailViewModel P_0, decimal P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Amount = P_1;
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "Amount")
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
		entry.SetBinding(Entry.TextProperty, typedBinding12);
		entry.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Numeric"));
		entry.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension25.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(207, 45)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)entry).SetDynamicResource(VisualElement.StyleProperty, dynamicResource25.Key);
		referenceExtension.Name = "reasonEditor";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 10];
		array3[0] = entry;
		array3[1] = grid;
		array3[2] = verticalStackLayout6;
		array3[3] = stackLayout;
		array3[4] = grid2;
		array3[5] = border;
		array3[6] = grid3;
		array3[7] = scrollView;
		array3[8] = grid4;
		array3[9] = clarificationDetail;
		object service3;
		xamlServiceProvider28.Add(typeFromHandle3, service3 = new SimpleValueTargetProvider(array3, SetFocusOnEntryCompletedBehavior.NextElementProperty, new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, clarificationDetail));
		xamlServiceProvider28.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider28.Add(typeof(IRootObjectProvider), service3);
		object obj = ((IMarkupExtension)referenceExtension).ProvideValue((IServiceProvider)xamlServiceProvider28);
		entry.SetValue(SetFocusOnEntryCompletedBehavior.NextElementProperty, (obj == null || !typeof(BindingBase).IsAssignableFrom(obj.GetType())) ? obj : obj);
		entry.SetValue(Entry.ReturnTypeProperty, ReturnType.Next);
		entry.SetValue(Element.AutomationIdProperty, "EntryAmount-ClarificationDetail");
		BindableProperty minimumValueProperty = AmountValidationBehavior.MinimumValueProperty;
		decimal.TryParse("0.01", NumberStyles.Number, CultureInfo.InvariantCulture, out var num);
		amountValidationBehavior.SetValue(minimumValueProperty, num);
		BindableProperty maximumValueProperty = AmountValidationBehavior.MaximumValueProperty;
		decimal.TryParse("9999999.99", NumberStyles.Number, CultureInfo.InvariantCulture, out var num2);
		amountValidationBehavior.SetValue(maximumValueProperty, num2);
		amountValidationBehavior.SetValue(AmountValidationBehavior.DecimalPlacesProperty, 2);
		((ICollection<Behavior>)entry.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)amountValidationBehavior);
		grid.Children.Add(entry);
		label12.SetValue(Grid.ColumnProperty, 2);
		dynamicResourceExtension26.Key = "MGTCMXS";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(216, 41)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider29);
		((IDynamicResourceHandler)label12).SetDynamicResource(Label.TextProperty, dynamicResource26.Key);
		label12.SetValue(Label.FontSizeProperty, 14.0);
		label12.SetValue(View.MarginProperty, new Thickness(0.0));
		label12.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label12.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label12.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		dynamicResourceExtension27.Key = "Default80";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(222, 41)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider30);
		((IDynamicResourceHandler)label12).SetDynamicResource(Label.TextColorProperty, dynamicResource27.Key);
		label12.SetValue(Element.AutomationIdProperty, "LblCurrency-ClarificationDetail");
		grid.Children.Add(label12);
		verticalStackLayout6.Children.Add(grid);
		stackLayout.Children.Add(verticalStackLayout6);
		verticalStackLayout7.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		staticResourceExtension3.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension6 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IProvideValueTarget);
		object[] array4 = new object[0 + 9];
		array4[0] = bindingExtension13;
		array4[1] = verticalStackLayout7;
		array4[2] = stackLayout;
		array4[3] = grid2;
		array4[4] = border;
		array4[5] = grid3;
		array4[6] = scrollView;
		array4[7] = grid4;
		array4[8] = clarificationDetail;
		object service4;
		xamlServiceProvider31.Add(typeFromHandle4, service4 = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, clarificationDetail));
		xamlServiceProvider31.Add(typeof(IReferenceProvider), service4);
		xamlServiceProvider31.Add(typeof(IRootObjectProvider), service4);
		xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(229, 33)));
		object converter3 = staticResourceExtension6.ProvideValue(xamlServiceProvider31);
		bindingExtension13.Converter = (IValueConverter)converter3;
		bindingExtension13.ConverterParameter = "AtmWithdrawalUnsuccessful,AtmWithdrawalUnrecognized";
		bindingExtension13.Path = "ClarificationData.ClarificationType";
		bindingExtension13.TypedBinding = new TypedBinding<ClarificationDetailViewModel, TypeOfClarification>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					return (((Clarification)obj2).ClarificationType, true);
				}
			}
			return ((TypeOfClarification, bool))default;
		}, (ClarificationDetailViewModel P_0, TypeOfClarification P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					((Clarification)obj2).ClarificationType = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "ClarificationType")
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
		verticalStackLayout7.SetBinding(VisualElement.IsVisibleProperty, typedBinding13);
		label13.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 0.0));
		dynamicResourceExtension28.Key = "LBL_ENT_INCARD";
		XamlServiceProvider xamlServiceProvider32 = new XamlServiceProvider();
		xamlServiceProvider32.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(232, 37)));
		DynamicResource dynamicResource28 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider32);
		((IDynamicResourceHandler)label13).SetDynamicResource(Label.TextProperty, dynamicResource28.Key);
		label13.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension29.Key = "Default100";
		XamlServiceProvider xamlServiceProvider33 = new XamlServiceProvider();
		xamlServiceProvider33.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(234, 37)));
		DynamicResource dynamicResource29 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension29).ProvideValue((IServiceProvider)xamlServiceProvider33);
		((IDynamicResourceHandler)label13).SetDynamicResource(Label.TextColorProperty, dynamicResource29.Key);
		label13.SetValue(Label.FontSizeProperty, 12.0);
		label13.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout7.Children.Add(label13);
		bindingExtension14.Path = "ClarificationData.CardNumber";
		bindingExtension14.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					return (((Clarification)obj2).CardNumber, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					((Clarification)obj2).CardNumber = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "CardNumber")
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
		entry2.SetBinding(Entry.TextProperty, typedBinding14);
		entry2.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Numeric"));
		entry2.SetValue(Entry.PlaceholderProperty, "0000 0000 0000 0000");
		dynamicResourceExtension30.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider34 = new XamlServiceProvider();
		xamlServiceProvider34.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(243, 37)));
		DynamicResource dynamicResource30 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension30).ProvideValue((IServiceProvider)xamlServiceProvider34);
		((IDynamicResourceHandler)entry2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource30.Key);
		entry2.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		entry2.SetValue(Element.AutomationIdProperty, "EntryCardNumber-ClarificationDetail");
		((ICollection<Behavior>)entry2.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)cardNumberFormattingBehavior);
		maxLengthBehavior.SetValue(MaxLengthBehavior.MaxLengthProperty, 19);
		((ICollection<Behavior>)entry2.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)maxLengthBehavior);
		verticalStackLayout7.Children.Add(entry2);
		stackLayout.Children.Add(verticalStackLayout7);
		label14.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 0.0));
		dynamicResourceExtension31.Key = "MGTCOR";
		XamlServiceProvider xamlServiceProvider35 = new XamlServiceProvider();
		xamlServiceProvider35.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(255, 33)));
		DynamicResource dynamicResource31 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension31).ProvideValue((IServiceProvider)xamlServiceProvider35);
		((IDynamicResourceHandler)label14).SetDynamicResource(Label.TextProperty, dynamicResource31.Key);
		label14.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension32.Key = "Default100";
		XamlServiceProvider xamlServiceProvider36 = new XamlServiceProvider();
		xamlServiceProvider36.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(257, 33)));
		DynamicResource dynamicResource32 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension32).ProvideValue((IServiceProvider)xamlServiceProvider36);
		((IDynamicResourceHandler)label14).SetDynamicResource(Label.TextColorProperty, dynamicResource32.Key);
		label14.SetValue(Label.FontSizeProperty, 12.0);
		label14.SetValue(Label.PaddingProperty, new Thickness(0.0));
		stackLayout.Children.Add(label14);
		editor.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		bindingExtension15.Path = "ClarificationData.Reason";
		bindingExtension15.TypedBinding = new TypedBinding<ClarificationDetailViewModel, string>((ClarificationDetailViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					return (((Clarification)obj2).Reason, true);
				}
			}
			return ((string, bool))default;
		}, (ClarificationDetailViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((ClarificationDetailViewModel)obj2).ClarificationData;
				if (obj2 != null)
				{
					((Clarification)obj2).Reason = P_1;
				}
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[2]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ClarificationData"),
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0.ClarificationData, "Reason")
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
		editor.SetBinding(Editor.TextProperty, typedBinding15);
		dynamicResourceExtension33.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider37 = new XamlServiceProvider();
		xamlServiceProvider37.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(264, 33)));
		DynamicResource dynamicResource33 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension33).ProvideValue((IServiceProvider)xamlServiceProvider37);
		((IDynamicResourceHandler)editor).SetDynamicResource(VisualElement.StyleProperty, dynamicResource33.Key);
		dynamicResourceExtension34.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider38 = new XamlServiceProvider();
		xamlServiceProvider38.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(265, 33)));
		DynamicResource dynamicResource34 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension34).ProvideValue((IServiceProvider)xamlServiceProvider38);
		((IDynamicResourceHandler)editor).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource34.Key);
		dynamicResourceExtension35.Key = "PHTOD";
		XamlServiceProvider xamlServiceProvider39 = new XamlServiceProvider();
		xamlServiceProvider39.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(266, 33)));
		DynamicResource dynamicResource35 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension35).ProvideValue((IServiceProvider)xamlServiceProvider39);
		((IDynamicResourceHandler)editor).SetDynamicResource(Editor.PlaceholderProperty, dynamicResource35.Key);
		editor.SetValue(VisualElement.HeightRequestProperty, 180.0);
		editor.SetValue(Element.AutomationIdProperty, "EditorReason-ClarificationDetail");
		stackLayout.Children.Add(editor);
		grid2.Children.Add(stackLayout);
		stackLayout2.SetValue(Grid.RowProperty, 1);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension36.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider40 = new XamlServiceProvider();
		xamlServiceProvider40.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(277, 35)));
		DynamicResource dynamicResource36 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension36).ProvideValue((IServiceProvider)xamlServiceProvider40);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource36.Key);
		dynamicResourceExtension37.Key = "BNTC";
		XamlServiceProvider xamlServiceProvider41 = new XamlServiceProvider();
		xamlServiceProvider41.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(278, 35)));
		DynamicResource dynamicResource37 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension37).ProvideValue((IServiceProvider)xamlServiceProvider41);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource37.Key);
		bindingExtension16.Path = "ContinueCommand";
		bindingExtension16.TypedBinding = new TypedBinding<ClarificationDetailViewModel, IAsyncRelayCommand>((ClarificationDetailViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ClarificationDetailViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding16);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnFinalized-ClarificationDetail");
		stackLayout2.Children.Add(button);
		grid2.Children.Add(stackLayout2);
		border.SetValue(Border.ContentProperty, grid2);
		grid3.Children.Add(border);
		scrollView.Content = grid3;
		grid4.Children.Add(scrollView);
		clarificationDetail.SetValue(ContentPage.ContentProperty, grid4);
	}
}
