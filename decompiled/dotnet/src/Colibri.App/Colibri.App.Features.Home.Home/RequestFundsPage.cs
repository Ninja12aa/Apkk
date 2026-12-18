using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using Colibri.App.Controls;
using Colibri.App.Controls.Behaviors;
using Colibri.App.ViewModels.Home.Home;
using CommunityToolkit.Maui.Behaviors;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Converters;

namespace Colibri.App.Features.Home.Home;

[XamlFilePath("Features/Home/Home/RequestFundsPage.xaml")]
public class RequestFundsPage : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry amountEntry;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Editor reasonEditor;

	public RequestFundsPage(RequestFundsViewModel vm)
	{
		InitializeComponent();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("amountEntry")]
	[MemberNotNull("reasonEditor")]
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
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Label label3 = new Label();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Label label4 = new Label();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		ReferenceExtension referenceExtension = new ReferenceExtension();
		AmountValidationBehavior amountValidationBehavior = new AmountValidationBehavior();
		Entry entry = new Entry();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Label label5 = new Label();
		Grid grid = new Grid();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label6 = new Label();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Editor editor = new Editor();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		Button button2 = new Button();
		StackLayout stackLayout2 = new StackLayout();
		Grid grid2 = new Grid();
		Border border = new Border();
		Grid grid3 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid4 = new Grid();
		RequestFundsPage requestFundsPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(requestFundsPage = this) ?? new NameScope());
		NameScope.SetNameScope(requestFundsPage, nameScope);
		grid4.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		entry.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("amountEntry", (object)entry);
		if (entry.StyleId == null)
		{
			entry.StyleId = "amountEntry";
		}
		label5.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		editor.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("reasonEditor", (object)editor);
		if (editor.StyleId == null)
		{
			editor.StyleId = "reasonEditor";
		}
		stackLayout2.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		amountEntry = entry;
		reasonEditor = editor;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(8, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)requestFundsPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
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
		dynamicResourceExtension3.Key = "LBTRF";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(23, 20)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 20)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-RequestFunds");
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
		grid2.SetValue(View.MarginProperty, new Thickness(0.0));
		grid2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		stackLayout.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(43, 29)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)stackLayout).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		stackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		dynamicResourceExtension7.Key = "LBTEAFR";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(48, 37)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource7.Key);
		label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension8.Key = "Default60";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(50, 37)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label2.SetValue(Label.FontSizeProperty, 14.0);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label2.SetValue(Element.AutomationIdProperty, "LblDescription-VerifyTransaction");
		stackLayout.Children.Add(label2);
		verticalStackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension9.Key = "LBTATR";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(59, 37)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextProperty, dynamicResource9.Key);
		label3.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension10.Key = "Default100";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(61, 37)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource10.Key);
		label3.SetValue(Label.FontSizeProperty, 12.0);
		label3.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 5.0));
		label3.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label3.SetValue(Element.AutomationIdProperty, "LblAmountText-Requestfunds");
		verticalStackLayout.Children.Add(label3);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		label4.SetValue(Grid.ColumnProperty, 0);
		label4.SetValue(Label.TextProperty, "$ ");
		label4.SetValue(Label.FontSizeProperty, 16.0);
		label4.SetValue(View.MarginProperty, new Thickness(0.0));
		label4.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label4.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label4.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		dynamicResourceExtension11.Key = "Default80";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(78, 41)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
		label4.SetValue(Element.AutomationIdProperty, "LblSymbolAmount-Requestfunds");
		grid.Children.Add(label4);
		entry.SetValue(Grid.ColumnProperty, 1);
		bindingExtension.Path = "Amount";
		bindingExtension.TypedBinding = new TypedBinding<RequestFundsViewModel, decimal>((RequestFundsViewModel P_0) => (P_0 != null) ? (P_0.Amount, true) : default((decimal, bool)), (RequestFundsViewModel P_0, decimal P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Amount = P_1;
			}
		}, new Tuple<Func<RequestFundsViewModel, object>, string>[1]
		{
			new Tuple<Func<RequestFundsViewModel, object>, string>((RequestFundsViewModel P_0) => P_0, "Amount")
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
		entry.SetBinding(Entry.TextProperty, typedBinding);
		entry.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Numeric"));
		entry.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension12.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(85, 45)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)entry).SetDynamicResource(VisualElement.StyleProperty, dynamicResource12.Key);
		referenceExtension.Name = "reasonEditor";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 10];
		array[0] = entry;
		array[1] = grid;
		array[2] = verticalStackLayout;
		array[3] = stackLayout;
		array[4] = grid2;
		array[5] = border;
		array[6] = grid3;
		array[7] = scrollView;
		array[8] = grid4;
		array[9] = requestFundsPage;
		object service;
		xamlServiceProvider13.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, SetFocusOnEntryCompletedBehavior.NextElementProperty, new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, requestFundsPage));
		xamlServiceProvider13.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider13.Add(typeof(IRootObjectProvider), service);
		object obj = ((IMarkupExtension)referenceExtension).ProvideValue((IServiceProvider)xamlServiceProvider13);
		entry.SetValue(SetFocusOnEntryCompletedBehavior.NextElementProperty, (obj == null || !typeof(BindingBase).IsAssignableFrom(obj.GetType())) ? obj : obj);
		entry.SetValue(Entry.ReturnTypeProperty, ReturnType.Next);
		entry.SetValue(Element.AutomationIdProperty, "EntryAmount-Requestfunds");
		BindableProperty minimumValueProperty = AmountValidationBehavior.MinimumValueProperty;
		decimal.TryParse("0.01", NumberStyles.Number, CultureInfo.InvariantCulture, out var num);
		amountValidationBehavior.SetValue(minimumValueProperty, num);
		BindableProperty maximumValueProperty = AmountValidationBehavior.MaximumValueProperty;
		decimal.TryParse("9999999.99", NumberStyles.Number, CultureInfo.InvariantCulture, out var num2);
		amountValidationBehavior.SetValue(maximumValueProperty, num2);
		amountValidationBehavior.SetValue(AmountValidationBehavior.DecimalPlacesProperty, 2);
		((ICollection<Behavior>)entry.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)amountValidationBehavior);
		grid.Children.Add(entry);
		label5.SetValue(Grid.ColumnProperty, 2);
		dynamicResourceExtension13.Key = "MGTCMXS";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(94, 41)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextProperty, dynamicResource13.Key);
		label5.SetValue(Label.FontSizeProperty, 14.0);
		label5.SetValue(View.MarginProperty, new Thickness(0.0));
		label5.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label5.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label5.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		dynamicResourceExtension14.Key = "Default80";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(100, 41)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
		label5.SetValue(Element.AutomationIdProperty, "LblCurrency-Requestfunds");
		grid.Children.Add(label5);
		verticalStackLayout.Children.Add(grid);
		stackLayout.Children.Add(verticalStackLayout);
		label6.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 0.0));
		dynamicResourceExtension15.Key = "LBTDN";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(106, 33)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource15.Key);
		label6.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		dynamicResourceExtension16.Key = "Default100";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(108, 33)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label6.SetValue(Label.FontSizeProperty, 12.0);
		label6.SetValue(Label.PaddingProperty, new Thickness(0.0));
		label6.SetValue(Element.AutomationIdProperty, "LblReasonText-RequestFunds");
		stackLayout.Children.Add(label6);
		editor.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		bindingExtension2.Path = "Reason";
		bindingExtension2.TypedBinding = new TypedBinding<RequestFundsViewModel, string>((RequestFundsViewModel P_0) => (P_0 != null) ? (P_0.Reason, true) : default((string, bool)), (RequestFundsViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Reason = P_1;
			}
		}, new Tuple<Func<RequestFundsViewModel, object>, string>[1]
		{
			new Tuple<Func<RequestFundsViewModel, object>, string>((RequestFundsViewModel P_0) => P_0, "Reason")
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
		editor.SetBinding(Editor.TextProperty, typedBinding2);
		dynamicResourceExtension17.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(116, 33)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)editor).SetDynamicResource(VisualElement.StyleProperty, dynamicResource17.Key);
		dynamicResourceExtension18.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(117, 33)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)editor).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource18.Key);
		editor.SetValue(Editor.PlaceholderProperty, "Escriba su mensaje aquí...");
		editor.SetValue(VisualElement.HeightRequestProperty, 180.0);
		editor.SetValue(InputView.MaxLengthProperty, 80);
		editor.SetValue(Element.AutomationIdProperty, "EditorReason-RequestFunds");
		stackLayout.Children.Add(editor);
		grid2.Children.Add(stackLayout);
		stackLayout2.SetValue(Grid.RowProperty, 1);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension19.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(129, 33)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource19.Key);
		dynamicResourceExtension20.Key = "BNTC";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(130, 33)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource20.Key);
		bindingExtension3.Path = "ContinueCommand";
		bindingExtension3.TypedBinding = new TypedBinding<RequestFundsViewModel, IAsyncRelayCommand>((RequestFundsViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<RequestFundsViewModel, object>, string>[1]
		{
			new Tuple<Func<RequestFundsViewModel, object>, string>((RequestFundsViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnContinue-RequestFunds");
		stackLayout2.Children.Add(button);
		button2.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension21.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(137, 33)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource21.Key);
		dynamicResourceExtension22.Key = "BNTCL";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(138, 33)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource22.Key);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		bindingExtension4.Path = "CancelCommand";
		bindingExtension4.TypedBinding = new TypedBinding<RequestFundsViewModel, IAsyncRelayCommand>((RequestFundsViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<RequestFundsViewModel, object>, string>[1]
		{
			new Tuple<Func<RequestFundsViewModel, object>, string>((RequestFundsViewModel P_0) => P_0, "CancelCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding4);
		button2.SetValue(Element.AutomationIdProperty, "BtnCancel-OriginAccount");
		stackLayout2.Children.Add(button2);
		grid2.Children.Add(stackLayout2);
		border.SetValue(Border.ContentProperty, grid2);
		grid3.Children.Add(border);
		scrollView.Content = grid3;
		grid4.Children.Add(scrollView);
		requestFundsPage.SetValue(ContentPage.ContentProperty, grid4);
	}
}
