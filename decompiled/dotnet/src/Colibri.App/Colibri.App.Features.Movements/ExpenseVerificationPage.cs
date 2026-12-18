using System;
using System.CodeDom.Compiler;
using Colibri.App.Controls;
using Colibri.App.Controls.Button;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Movements;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Movements;

[XamlFilePath("Features/Movements/ExpenseVerificationPage.xaml")]
public class ExpenseVerificationPage : BasePage
{
	public ExpenseVerificationPage(ExpenseVerificationViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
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
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		Label label10 = new Label();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Label label11 = new Label();
		string value = "\uf030";
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		IconTextButton iconTextButton = new IconTextButton();
		string value2 = "\uf07c";
		DynamicResourceExtension dynamicResourceExtension28 = new DynamicResourceExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension29 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension30 = new DynamicResourceExtension();
		IconTextButton iconTextButton2 = new IconTextButton();
		Grid grid = new Grid();
		VerticalStackLayout verticalStackLayout5 = new VerticalStackLayout();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension31 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension32 = new DynamicResourceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension33 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension34 = new DynamicResourceExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		Button button2 = new Button();
		StackLayout stackLayout2 = new StackLayout();
		Grid grid2 = new Grid();
		Border border = new Border();
		Grid grid3 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid4 = new Grid();
		ExpenseVerificationPage expenseVerificationPage;
		NameScope value3 = (NameScope)(NameScope.GetNameScope(expenseVerificationPage = this) ?? new NameScope());
		NameScope.SetNameScope(expenseVerificationPage, value3);
		grid4.transientNamescope = value3;
		customNavBar.transientNamescope = value3;
		scrollView.transientNamescope = value3;
		grid3.transientNamescope = value3;
		label.transientNamescope = value3;
		border.transientNamescope = value3;
		grid2.transientNamescope = value3;
		stackLayout.transientNamescope = value3;
		verticalStackLayout.transientNamescope = value3;
		label2.transientNamescope = value3;
		label3.transientNamescope = value3;
		formattedString.transientNamescope = value3;
		span.transientNamescope = value3;
		span2.transientNamescope = value3;
		verticalStackLayout2.transientNamescope = value3;
		label4.transientNamescope = value3;
		label5.transientNamescope = value3;
		verticalStackLayout3.transientNamescope = value3;
		label6.transientNamescope = value3;
		label7.transientNamescope = value3;
		verticalStackLayout4.transientNamescope = value3;
		label8.transientNamescope = value3;
		label9.transientNamescope = value3;
		verticalStackLayout5.transientNamescope = value3;
		label10.transientNamescope = value3;
		label11.transientNamescope = value3;
		grid.transientNamescope = value3;
		iconTextButton.transientNamescope = value3;
		iconTextButton2.transientNamescope = value3;
		stackLayout2.transientNamescope = value3;
		button.transientNamescope = value3;
		button2.transientNamescope = value3;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)expenseVerificationPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid4.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(20, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid3).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "LBL_TL_EXPSVERIF";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(23, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-ExpenseVerification");
		grid3.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension5.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(33, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource5.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		stackLayout.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(41, 29)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)stackLayout).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		verticalStackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension7.Key = "LBTA";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(47, 37)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource7.Key);
		label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension8.Key = "Default100";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(49, 37)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label2.SetValue(Label.FontSizeProperty, 12.0);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout.Children.Add(label2);
		label3.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension9.Key = "Default80";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(56, 37)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
		label3.SetValue(Label.FontSizeProperty, 16.0);
		label3.SetValue(View.MarginProperty, new Thickness(0.0));
		label3.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension.Path = "SelectedMovement.BalanceFmt";
		bindingExtension.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, string>((ExpenseVerificationViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					return (((Movement)obj).BalanceFmt, true);
				}
			}
			return ((string, bool))default;
		}, (ExpenseVerificationViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					((Movement)obj).BalanceFmt = P_1;
				}
			}
		}, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[2]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "SelectedMovement"),
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0.SelectedMovement, "BalanceFmt")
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
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(65, 49)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextColorProperty, dynamicResource10.Key);
		span.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span);
		dynamicResourceExtension11.Key = "MGTCMXS";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(68, 49)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextProperty, dynamicResource11.Key);
		dynamicResourceExtension12.Key = "Default80";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(69, 49)));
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
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(79, 37)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource13.Key);
		label4.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension14.Key = "Default100";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(81, 37)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
		label4.SetValue(Label.FontSizeProperty, 12.0);
		label4.SetValue(View.MarginProperty, new Thickness(0.0));
		label4.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout2.Children.Add(label4);
		bindingExtension2.Path = "SelectedMovement.Date";
		bindingExtension2.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, string>((ExpenseVerificationViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					return (((Movement)obj).Date, true);
				}
			}
			return ((string, bool))default;
		}, (ExpenseVerificationViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					((Movement)obj).Date = P_1;
				}
			}
		}, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[2]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "SelectedMovement"),
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0.SelectedMovement, "Date")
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
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(90, 37)));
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
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(100, 37)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource16.Key);
		label6.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension17.Key = "Default100";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(102, 37)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource17.Key);
		label6.SetValue(Label.FontSizeProperty, 12.0);
		label6.SetValue(View.MarginProperty, new Thickness(0.0));
		label6.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout3.Children.Add(label6);
		bindingExtension3.Path = "SelectedMovement.AutorizationNumber";
		bindingExtension3.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, string>((ExpenseVerificationViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					return (((Movement)obj).AutorizationNumber, true);
				}
			}
			return ((string, bool))default;
		}, (ExpenseVerificationViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					((Movement)obj).AutorizationNumber = P_1;
				}
			}
		}, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[2]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "SelectedMovement"),
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0.SelectedMovement, "AutorizationNumber")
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
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(111, 37)));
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
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(121, 37)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextProperty, dynamicResource19.Key);
		label8.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension20.Key = "Default100";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(123, 37)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
		label8.SetValue(Label.FontSizeProperty, 12.0);
		label8.SetValue(View.MarginProperty, new Thickness(0.0));
		label8.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout4.Children.Add(label8);
		bindingExtension4.Path = "SelectedMovement.Description";
		bindingExtension4.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, string>((ExpenseVerificationViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					return (((Movement)obj).Description, true);
				}
			}
			return ((string, bool))default;
		}, (ExpenseVerificationViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((ExpenseVerificationViewModel)obj).SelectedMovement;
				if (obj != null)
				{
					((Movement)obj).Description = P_1;
				}
			}
		}, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[2]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "SelectedMovement"),
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0.SelectedMovement, "Description")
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
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(132, 37)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource21.Key);
		label9.SetValue(Label.FontSizeProperty, 16.0);
		label9.SetValue(View.MarginProperty, new Thickness(0.0));
		label9.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label9.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout4.Children.Add(label9);
		stackLayout.Children.Add(verticalStackLayout4);
		dynamicResourceExtension22.Key = "LBL_PCK_SELOP";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(142, 37)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextProperty, dynamicResource22.Key);
		label10.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension23.Key = "Default100";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(144, 37)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource23.Key);
		label10.SetValue(Label.FontSizeProperty, 12.0);
		label10.SetValue(View.MarginProperty, new Thickness(0.0));
		label10.SetValue(Label.PaddingProperty, new Thickness(0.0));
		verticalStackLayout5.Children.Add(label10);
		bindingExtension5.Path = "AttachmentFileName";
		bindingExtension5.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, string>((ExpenseVerificationViewModel P_0) => (P_0 != null) ? (P_0.AttachmentFileName, true) : default((string, bool)), (ExpenseVerificationViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.AttachmentFileName = P_1;
			}
		}, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[1]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "AttachmentFileName")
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
		label11.SetBinding(Label.TextProperty, typedBinding5);
		label11.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label11.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension24.Key = "Default80";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(153, 37)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextColorProperty, dynamicResource24.Key);
		label11.SetValue(Label.FontSizeProperty, 16.0);
		label11.SetValue(View.MarginProperty, new Thickness(0.0));
		label11.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label11.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout5.Children.Add(label11);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Star)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 0.0));
		grid.SetValue(View.HorizontalOptionsProperty, LayoutOptions.FillAndExpand);
		iconTextButton.SetValue(Grid.ColumnProperty, 0);
		iconTextButton.SetValue(IconTextButton.TextProperty, "Tomar foto");
		iconTextButton.SetValue(IconTextButton.ImagePositionProperty, ImagePosition.Top);
		iconTextButton.SetValue(IconTextButton.ImageSizeProperty, 30.0);
		iconTextButton.SetValue(IconTextButton.GlyphProperty, value);
		iconTextButton.SetValue(IconTextButton.GlyphFontFamilyProperty, "FASolid");
		dynamicResourceExtension25.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(170, 41)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)iconTextButton).SetDynamicResource(IconTextButton.GlyphColorProperty, dynamicResource25.Key);
		bindingExtension6.Path = "TakePhotoCommand";
		bindingExtension6.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, IAsyncRelayCommand>((ExpenseVerificationViewModel P_0) => (P_0 != null) ? (P_0.TakePhotoCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[1]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "TakePhotoCommand")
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
		iconTextButton.SetBinding(IconTextButton.CommandProperty, typedBinding6);
		iconTextButton.SetValue(IconTextButton.BorderThicknessProperty, 2.0);
		dynamicResourceExtension26.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(173, 41)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)iconTextButton).SetDynamicResource(IconTextButton.BorderColorProperty, dynamicResource26.Key);
		iconTextButton.SetValue(IconTextButton.FontSizeProperty, 14.0);
		dynamicResourceExtension27.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(175, 41)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)iconTextButton).SetDynamicResource(IconTextButton.TextColorProperty, dynamicResource27.Key);
		iconTextButton.SetValue(View.MarginProperty, new Thickness(10.0, 0.0));
		iconTextButton.SetValue(TemplatedView.PaddingProperty, new Thickness(10.0));
		grid.Children.Add(iconTextButton);
		iconTextButton2.SetValue(Grid.ColumnProperty, 1);
		iconTextButton2.SetValue(IconTextButton.TextProperty, "Seleccionar archivo");
		iconTextButton2.SetValue(IconTextButton.ImagePositionProperty, ImagePosition.Top);
		iconTextButton2.SetValue(IconTextButton.ImageSizeProperty, 30.0);
		iconTextButton2.SetValue(IconTextButton.GlyphProperty, value2);
		iconTextButton2.SetValue(IconTextButton.GlyphFontFamilyProperty, "FASolid");
		dynamicResourceExtension28.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(186, 41)));
		DynamicResource dynamicResource28 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider28);
		((IDynamicResourceHandler)iconTextButton2).SetDynamicResource(IconTextButton.GlyphColorProperty, dynamicResource28.Key);
		bindingExtension7.Path = "FilePickerCommand";
		bindingExtension7.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, IAsyncRelayCommand>((ExpenseVerificationViewModel P_0) => (P_0 != null) ? (P_0.FilePickerCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[1]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "FilePickerCommand")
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
		iconTextButton2.SetBinding(IconTextButton.CommandProperty, typedBinding7);
		iconTextButton2.SetValue(IconTextButton.BackgroundColorProperty, Colors.Transparent);
		iconTextButton2.SetValue(IconTextButton.BorderThicknessProperty, 2.0);
		dynamicResourceExtension29.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(190, 41)));
		DynamicResource dynamicResource29 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension29).ProvideValue((IServiceProvider)xamlServiceProvider29);
		((IDynamicResourceHandler)iconTextButton2).SetDynamicResource(IconTextButton.BorderColorProperty, dynamicResource29.Key);
		iconTextButton2.SetValue(IconTextButton.FontSizeProperty, 14.0);
		dynamicResourceExtension30.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(192, 41)));
		DynamicResource dynamicResource30 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension30).ProvideValue((IServiceProvider)xamlServiceProvider30);
		((IDynamicResourceHandler)iconTextButton2).SetDynamicResource(IconTextButton.TextColorProperty, dynamicResource30.Key);
		iconTextButton2.SetValue(View.MarginProperty, new Thickness(10.0, 0.0));
		iconTextButton2.SetValue(TemplatedView.PaddingProperty, new Thickness(10.0));
		grid.Children.Add(iconTextButton2);
		verticalStackLayout5.Children.Add(grid);
		stackLayout.Children.Add(verticalStackLayout5);
		grid2.Children.Add(stackLayout);
		stackLayout2.SetValue(Grid.RowProperty, 2);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 0.0));
		stackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension31.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(205, 35)));
		DynamicResource dynamicResource31 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension31).ProvideValue((IServiceProvider)xamlServiceProvider31);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource31.Key);
		dynamicResourceExtension32.Key = "BNTYC";
		XamlServiceProvider xamlServiceProvider32 = new XamlServiceProvider();
		xamlServiceProvider32.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(206, 35)));
		DynamicResource dynamicResource32 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension32).ProvideValue((IServiceProvider)xamlServiceProvider32);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource32.Key);
		bindingExtension8.Path = "ContinueCommand";
		bindingExtension8.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, IAsyncRelayCommand>((ExpenseVerificationViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[1]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnFinalized-ExpenseVerification");
		stackLayout2.Children.Add(button);
		dynamicResourceExtension33.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider33 = new XamlServiceProvider();
		xamlServiceProvider33.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(212, 37)));
		DynamicResource dynamicResource33 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension33).ProvideValue((IServiceProvider)xamlServiceProvider33);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource33.Key);
		dynamicResourceExtension34.Key = "BNTNC";
		XamlServiceProvider xamlServiceProvider34 = new XamlServiceProvider();
		xamlServiceProvider34.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(213, 37)));
		DynamicResource dynamicResource34 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension34).ProvideValue((IServiceProvider)xamlServiceProvider34);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource34.Key);
		bindingExtension9.Path = "CancelCommand";
		bindingExtension9.TypedBinding = new TypedBinding<ExpenseVerificationViewModel, IAsyncRelayCommand>((ExpenseVerificationViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ExpenseVerificationViewModel, object>, string>[1]
		{
			new Tuple<Func<ExpenseVerificationViewModel, object>, string>((ExpenseVerificationViewModel P_0) => P_0, "CancelCommand")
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
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnCancel-ExpenseVerification");
		stackLayout2.Children.Add(button2);
		grid2.Children.Add(stackLayout2);
		border.SetValue(Border.ContentProperty, grid2);
		grid3.Children.Add(border);
		scrollView.Content = grid3;
		grid4.Children.Add(scrollView);
		expenseVerificationPage.SetValue(ContentPage.ContentProperty, grid4);
	}
}
