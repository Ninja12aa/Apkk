using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.Controls;
using Colibri.App.Controls.Alert;
using Colibri.App.Helpers;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Movements;
using CommunityToolkit.Maui.Core;
using CommunityToolkit.Maui.Extensions;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Movements;

[XamlFilePath("Features/Movements/ReplacementDueToTheftOrLoss.xaml")]
public class ReplacementDueToTheftOrLoss : BasePage
{
	private readonly ReplacementDueToTheftOrLossViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Label LblPickerValue;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Label LblPickerChevron;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private CheckBox CheckBox;

	public ReplacementDueToTheftOrLoss(ReplacementDueToTheftOrLossViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		_vm = vm;
		BindingContext = vm;
	}

	public async Task LoadInitialDataAsync(Account account)
	{
		await _vm.LoadInitialDataAsync(account);
	}

	private async void OnPickerTapped(object sender, TappedEventArgs e)
	{
		if (_vm.PickerOptions != null && _vm.PickerOptions.Count != 0)
		{
			string copy = TextResourceProvider.GetCopy("LBTSOC");
			PickerPopup pickerPopup = new PickerPopup(copy, _vm.PickerOptions);
			Page page = Shell.Current?.CurrentPage;
			if (page != null && await page.ShowPopupAsync(pickerPopup) is IPopupResult<PickerItem> { WasDismissedByTappingOutsideOfPopup: false } popupResult)
			{
				_vm.SelectedOption = popupResult.Result;
			}
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("LblPickerValue")]
	[MemberNotNull("LblPickerChevron")]
	[MemberNotNull("CheckBox")]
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
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label2 = new Label();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label3 = new Label();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Label label4 = new Label();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Label label5 = new Label();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Span span = new Span();
		BindingExtension bindingExtension2 = new BindingExtension();
		Span span2 = new Span();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Span span3 = new Span();
		FormattedString formattedString = new FormattedString();
		Label label6 = new Label();
		StackLayout stackLayout = new StackLayout();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		CheckBox checkBox = new CheckBox();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		Span span4 = new Span();
		BindingExtension bindingExtension4 = new BindingExtension();
		Span span5 = new Span();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Span span6 = new Span();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		Span span7 = new Span();
		FormattedString formattedString2 = new FormattedString();
		BindingExtension bindingExtension5 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
		Label label7 = new Label();
		Grid grid2 = new Grid();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Label label8 = new Label();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension28 = new DynamicResourceExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		Button button2 = new Button();
		StackLayout stackLayout2 = new StackLayout();
		Grid grid3 = new Grid();
		Border border = new Border();
		Grid grid4 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid5 = new Grid();
		ReplacementDueToTheftOrLoss replacementDueToTheftOrLoss;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(replacementDueToTheftOrLoss = this) ?? new NameScope());
		NameScope.SetNameScope(replacementDueToTheftOrLoss, nameScope);
		grid5.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid4.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("LblPickerValue", (object)label2);
		if (label2.StyleId == null)
		{
			label2.StyleId = "LblPickerValue";
		}
		label3.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("LblPickerChevron", (object)label3);
		if (label3.StyleId == null)
		{
			label3.StyleId = "LblPickerChevron";
		}
		boxView.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		span3.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		checkBox.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CheckBox", (object)checkBox);
		if (checkBox.StyleId == null)
		{
			checkBox.StyleId = "CheckBox";
		}
		label7.transientNamescope = nameScope;
		formattedString2.transientNamescope = nameScope;
		span4.transientNamescope = nameScope;
		span5.transientNamescope = nameScope;
		span6.transientNamescope = nameScope;
		span7.transientNamescope = nameScope;
		tapGestureRecognizer2.transientNamescope = nameScope;
		stackLayout2.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		LblPickerValue = label2;
		LblPickerChevron = label3;
		CheckBox = checkBox;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)replacementDueToTheftOrLoss).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid5.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid5.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(18, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid4).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "LBTRRC";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(21, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(24, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-ReplacementDueToTheftOrLoss");
		grid4.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension5.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(31, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource5.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		stackLayout.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(39, 29)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)stackLayout).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		tapGestureRecognizer.Tapped += replacementDueToTheftOrLoss.OnPickerTapped;
		grid.GestureRecognizers.Add(tapGestureRecognizer);
		label2.SetValue(Grid.ColumnProperty, 0);
		bindingExtension.Path = "PickerDisplayText";
		bindingExtension.TypedBinding = new TypedBinding<ReplacementDueToTheftOrLossViewModel, string>((ReplacementDueToTheftOrLossViewModel P_0) => (P_0 != null) ? (P_0.PickerDisplayText, true) : default((string, bool)), null, new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>[1]
		{
			new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>((ReplacementDueToTheftOrLossViewModel P_0) => P_0, "PickerDisplayText")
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
		label2.SetBinding(Label.TextProperty, typedBinding);
		label2.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension7.Key = "Default60";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(50, 37)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label2.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		grid.Children.Add(label2);
		label3.SetValue(Grid.ColumnProperty, 1);
		label3.SetValue(Label.FontFamilyProperty, "FASolid");
		label3.SetValue(Label.TextProperty, "\uf078");
		label3.SetValue(Label.FontSizeProperty, 12.0);
		dynamicResourceExtension8.Key = "Default60";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(58, 37)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label3.SetValue(View.MarginProperty, new Thickness(8.0, 0.0, 0.0, 0.0));
		grid.Children.Add(label3);
		boxView.SetValue(Grid.ColumnSpanProperty, 2);
		boxView.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		boxView.SetValue(VisualElement.HeightRequestProperty, 1.0);
		dynamicResourceExtension9.Key = "Default40";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(65, 37)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)boxView).SetDynamicResource(BoxView.ColorProperty, dynamicResource9.Key);
		grid.Children.Add(boxView);
		stackLayout.Children.Add(grid);
		label4.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension10.Key = "LBTSDP2";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(73, 33)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource10.Key);
		label4.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension11.Key = "Default60";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(75, 33)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
		label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label4.SetValue(Element.AutomationIdProperty, "Lbl1-ReplacementDueToTheftOrLoss");
		stackLayout.Children.Add(label4);
		label5.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension12.Key = "LBTCSC";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(81, 33)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextProperty, dynamicResource12.Key);
		label5.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension13.Key = "Default60";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(83, 33)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
		label5.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label5.SetValue(Element.AutomationIdProperty, "Lbl2-ReplacementDueToTheftOrLoss");
		stackLayout.Children.Add(label5);
		label6.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label6.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension14.Key = "Default60";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(90, 33)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
		label6.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label6.SetValue(Element.AutomationIdProperty, "Lbl3-ReplacementDueToTheftOrLoss");
		dynamicResourceExtension15.Key = "MGTRCW";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(95, 47)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextProperty, dynamicResource15.Key);
		formattedString.Spans.Add(span);
		bindingExtension2.Path = "ReplacementCost";
		bindingExtension2.TypedBinding = new TypedBinding<ReplacementDueToTheftOrLossViewModel, string>((ReplacementDueToTheftOrLossViewModel P_0) => (P_0 != null) ? (P_0.ReplacementCost, true) : default((string, bool)), (ReplacementDueToTheftOrLossViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ReplacementCost = P_1;
			}
		}, new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>[1]
		{
			new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>((ReplacementDueToTheftOrLossViewModel P_0) => P_0, "ReplacementCost")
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
		span2.SetBinding(Span.TextProperty, typedBinding2);
		span2.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span2);
		dynamicResourceExtension16.Key = "MGTMIVA";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(97, 47)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)span3).SetDynamicResource(Span.TextProperty, dynamicResource16.Key);
		span3.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span3);
		label6.SetValue(Label.FormattedTextProperty, formattedString);
		stackLayout.Children.Add(label6);
		grid3.Children.Add(stackLayout);
		grid2.SetValue(Grid.RowProperty, 1);
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(5.0, 20.0));
		bindingExtension3.Path = "AcceptTyc";
		bindingExtension3.TypedBinding = new TypedBinding<ReplacementDueToTheftOrLossViewModel, bool>((ReplacementDueToTheftOrLossViewModel P_0) => (P_0 != null) ? (P_0.AcceptTyc, true) : default((bool, bool)), (ReplacementDueToTheftOrLossViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.AcceptTyc = P_1;
			}
		}, new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>[1]
		{
			new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>((ReplacementDueToTheftOrLossViewModel P_0) => P_0, "AcceptTyc")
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
		checkBox.SetBinding(CheckBox.IsCheckedProperty, typedBinding3);
		checkBox.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		checkBox.SetValue(VisualElement.ScaleProperty, 1.3);
		dynamicResourceExtension17.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(112, 33)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)checkBox).SetDynamicResource(CheckBox.ColorProperty, dynamicResource17.Key);
		checkBox.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		checkBox.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 10.0, 10.0));
		grid2.Children.Add(checkBox);
		label7.SetValue(Grid.ColumnProperty, 1);
		label7.SetValue(Label.FontSizeProperty, 14.0);
		label7.SetValue(View.MarginProperty, new Thickness(0.0));
		label7.SetValue(Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		label7.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label7.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label7.SetValue(Label.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension18.Key = "Default80";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(130, 33)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource18.Key);
		span4.SetValue(Span.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension19.Key = "LBTAR";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(133, 78)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)span4).SetDynamicResource(Span.TextProperty, dynamicResource19.Key);
		formattedString2.Spans.Add(span4);
		span5.SetValue(Span.FontAutoScalingEnabledProperty, false);
		bindingExtension4.Path = "ReplacementCost";
		bindingExtension4.TypedBinding = new TypedBinding<ReplacementDueToTheftOrLossViewModel, string>((ReplacementDueToTheftOrLossViewModel P_0) => (P_0 != null) ? (P_0.ReplacementCost, true) : default((string, bool)), (ReplacementDueToTheftOrLossViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ReplacementCost = P_1;
			}
		}, new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>[1]
		{
			new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>((ReplacementDueToTheftOrLossViewModel P_0) => P_0, "ReplacementCost")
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
		span5.SetBinding(Span.TextProperty, typedBinding4);
		formattedString2.Spans.Add(span5);
		span6.SetValue(Span.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension20.Key = "LBTAR2";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(135, 78)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)span6).SetDynamicResource(Span.TextProperty, dynamicResource20.Key);
		formattedString2.Spans.Add(span6);
		span7.SetValue(Span.FontAutoScalingEnabledProperty, false);
		dynamicResourceExtension21.Key = "LBTTAC";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(138, 45)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)span7).SetDynamicResource(Span.TextProperty, dynamicResource21.Key);
		dynamicResourceExtension22.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(139, 45)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)span7).SetDynamicResource(Span.TextColorProperty, dynamicResource22.Key);
		span7.SetValue(Span.TextDecorationsProperty, TextDecorations.Underline);
		formattedString2.Spans.Add(span7);
		label7.SetValue(Label.FormattedTextProperty, formattedString2);
		bindingExtension5.Path = "TyCCommand";
		bindingExtension5.TypedBinding = new TypedBinding<ReplacementDueToTheftOrLossViewModel, IAsyncRelayCommand>((ReplacementDueToTheftOrLossViewModel P_0) => (P_0 != null) ? (P_0.TyCCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>[1]
		{
			new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>((ReplacementDueToTheftOrLossViewModel P_0) => P_0, "TyCCommand")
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
		tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding5);
		label7.GestureRecognizers.Add(tapGestureRecognizer2);
		grid2.Children.Add(label7);
		grid3.Children.Add(grid2);
		stackLayout2.SetValue(Grid.RowProperty, 2);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 0.0));
		stackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension23.Key = "LBTCYR";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(154, 33)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextProperty, dynamicResource23.Key);
		label8.SetValue(Label.FontSizeProperty, 14.0);
		label8.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		dynamicResourceExtension24.Key = "Default60";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(157, 33)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource24.Key);
		label8.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label8.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		stackLayout2.Children.Add(label8);
		dynamicResourceExtension25.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(162, 35)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource25.Key);
		dynamicResourceExtension26.Key = "BNTYC";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(163, 35)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource26.Key);
		bindingExtension6.Path = "ContinueCommand";
		bindingExtension6.TypedBinding = new TypedBinding<ReplacementDueToTheftOrLossViewModel, IAsyncRelayCommand>((ReplacementDueToTheftOrLossViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>[1]
		{
			new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>((ReplacementDueToTheftOrLossViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding6);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnFinalized-ReplacementDueToTheftOrLoss");
		stackLayout2.Children.Add(button);
		dynamicResourceExtension27.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(168, 37)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource27.Key);
		dynamicResourceExtension28.Key = "BNTNC";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(169, 37)));
		DynamicResource dynamicResource28 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider28);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource28.Key);
		bindingExtension7.Path = "CancelCommand";
		bindingExtension7.TypedBinding = new TypedBinding<ReplacementDueToTheftOrLossViewModel, IAsyncRelayCommand>((ReplacementDueToTheftOrLossViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>[1]
		{
			new Tuple<Func<ReplacementDueToTheftOrLossViewModel, object>, string>((ReplacementDueToTheftOrLossViewModel P_0) => P_0, "CancelCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding7);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnCancel-ReplacementDueToTheftOrLoss");
		stackLayout2.Children.Add(button2);
		grid3.Children.Add(stackLayout2);
		border.SetValue(Border.ContentProperty, grid3);
		grid4.Children.Add(border);
		scrollView.Content = grid4;
		grid5.Children.Add(scrollView);
		replacementDueToTheftOrLoss.SetValue(ContentPage.ContentProperty, grid5);
	}
}
