using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Behaviors;
using Colibri.App.Models.Home;
using Colibri.App.Models.Transfer;
using Colibri.App.ViewModels.Home.Transfer;
using CommunityToolkit.Maui.Converters;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Converters;

namespace Colibri.App.Features.Home.Transfer;

[XamlFilePath("Features/Home/Transfer/VerifyTransaction.xaml")]
public class VerifyTransaction : BasePage
{
	private readonly VerifyTransactionViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry VerificationCodeEntrySMS;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry VerificationCodeEntryEmail;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry SecretUserEntry;

	public VerifyTransaction()
	{
		InitializeComponent();
	}

	public VerifyTransaction(VerifyTransactionViewModel vm, Transaction transaction, Account account)
	{
		InitializeComponent();
		HideTabBar();
		_vm = vm;
		vm.TransferData = transaction;
		vm.CurrentAccount = account;
		Loaded += Page_Loaded;
		BindingContext = vm;
	}

	private async void Page_Loaded(object sender, EventArgs e)
	{
		await _vm.LoadInitialDataAsync();
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("VerificationCodeEntrySMS")]
	[MemberNotNull("VerificationCodeEntryEmail")]
	[MemberNotNull("SecretUserEntry")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Label label2 = new Label();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label3 = new Label();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		Label label4 = new Label();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Label label5 = new Label();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		MaxLengthBehavior maxLengthBehavior = new MaxLengthBehavior();
		Entry entry = new Entry();
		StackLayout stackLayout2 = new StackLayout();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		MaxLengthBehavior maxLengthBehavior2 = new MaxLengthBehavior();
		Entry entry2 = new Entry();
		StackLayout stackLayout3 = new StackLayout();
		BindingExtension bindingExtension6 = new BindingExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Entry entry3 = new Entry();
		BindingExtension bindingExtension9 = new BindingExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Button button = new Button();
		Grid grid = new Grid();
		StackLayout stackLayout4 = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		Label label6 = new Label();
		BindingExtension bindingExtension12 = new BindingExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		Span span = new Span();
		BindingExtension bindingExtension14 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Span span2 = new Span();
		FormattedString formattedString = new FormattedString();
		Label label7 = new Label();
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension();
		BindingExtension bindingExtension15 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		Span span3 = new Span();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		Span span4 = new Span();
		FormattedString formattedString2 = new FormattedString();
		BindingExtension bindingExtension16 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		Label label8 = new Label();
		StackLayout stackLayout5 = new StackLayout();
		StackLayout stackLayout6 = new StackLayout();
		BindingExtension bindingExtension17 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		BindingExtension bindingExtension18 = new BindingExtension();
		BindingExtension bindingExtension19 = new BindingExtension();
		Button button2 = new Button();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		BindingExtension bindingExtension20 = new BindingExtension();
		Button button3 = new Button();
		StackLayout stackLayout7 = new StackLayout();
		Grid grid2 = new Grid();
		Border border = new Border();
		Grid grid3 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid4 = new Grid();
		VerifyTransaction verifyTransaction;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(verifyTransaction = this) ?? new NameScope());
		NameScope.SetNameScope(verifyTransaction, nameScope);
		grid4.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		stackLayout6.transientNamescope = nameScope;
		stackLayout2.transientNamescope = nameScope;
		entry.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("VerificationCodeEntrySMS", (object)entry);
		if (entry.StyleId == null)
		{
			entry.StyleId = "VerificationCodeEntrySMS";
		}
		stackLayout3.transientNamescope = nameScope;
		entry2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("VerificationCodeEntryEmail", (object)entry2);
		if (entry2.StyleId == null)
		{
			entry2.StyleId = "VerificationCodeEntryEmail";
		}
		stackLayout4.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		entry3.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("SecretUserEntry", (object)entry3);
		if (entry3.StyleId == null)
		{
			entry3.StyleId = "SecretUserEntry";
		}
		button.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		stackLayout5.transientNamescope = nameScope;
		label7.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		formattedString2.transientNamescope = nameScope;
		span3.transientNamescope = nameScope;
		span4.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		stackLayout7.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		button3.transientNamescope = nameScope;
		VerificationCodeEntrySMS = entry;
		VerificationCodeEntryEmail = entry2;
		SecretUserEntry = entry3;
		verifyTransaction.Resources = resourceDictionary;
		ICommunityToolkitValueConverter value = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("InvertedBoolConverter", value);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)verifyTransaction).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		verifyTransaction.Resources = resourceDictionary;
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid4.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid3.SetValue(Grid.RowProperty, 1);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		label.SetValue(Grid.RowProperty, 0);
		label.SetValue(Label.TextProperty, "Validación");
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension2.Key = "Default80";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 20)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource2.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-TransferC2C");
		grid3.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension3.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(37, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource3.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		stackLayout.SetValue(Grid.RowProperty, 0);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension4.Key = "LBTVT";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(48, 33)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource4.Key);
		dynamicResourceExtension5.Key = "Default60";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(49, 33)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label2.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		label2.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label2.SetValue(Element.AutomationIdProperty, "LblDescription-VerifyTransaction");
		stackLayout.Children.Add(label2);
		dynamicResourceExtension6.Key = "LBTISMS";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(54, 33)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextProperty, dynamicResource6.Key);
		dynamicResourceExtension7.Key = "Default60";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(55, 33)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label3.SetValue(View.MarginProperty, new Thickness(0.0, 5.0));
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label3.SetValue(Element.AutomationIdProperty, "LblDescription-VerifyTransaction");
		stackLayout.Children.Add(label3);
		dynamicResourceExtension8.Key = "LBTIMAIL";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(60, 33)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource8.Key);
		dynamicResourceExtension9.Key = "Default60";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(61, 33)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
		label4.SetValue(View.MarginProperty, new Thickness(0.0, 5.0));
		label4.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label4.SetValue(Element.AutomationIdProperty, "LblDescription-VerifyTransaction");
		stackLayout.Children.Add(label4);
		dynamicResourceExtension10.Key = "LBTIPWD";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(66, 33)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextProperty, dynamicResource10.Key);
		dynamicResourceExtension11.Key = "Default60";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(67, 33)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
		label5.SetValue(View.MarginProperty, new Thickness(0.0, 5.0));
		label5.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label5.SetValue(Element.AutomationIdProperty, "LblDescription-VerifyTransaction");
		stackLayout.Children.Add(label5);
		grid2.Children.Add(stackLayout);
		stackLayout6.SetValue(Grid.RowProperty, 1);
		stackLayout6.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout6.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		stackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		dynamicResourceExtension12.Key = "LBTVSMS";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(81, 41)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)entry).SetDynamicResource(Entry.PlaceholderProperty, dynamicResource12.Key);
		bindingExtension.Path = "CodeVerificationSms";
		bindingExtension.TypedBinding = new TypedBinding<VerifyTransactionViewModel, string>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.CodeVerificationSms, true) : default((string, bool)), (VerifyTransactionViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.CodeVerificationSms = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "CodeVerificationSms")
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
		staticResourceExtension.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension5 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 10];
		array[0] = bindingExtension2;
		array[1] = entry;
		array[2] = stackLayout2;
		array[3] = stackLayout6;
		array[4] = grid2;
		array[5] = border;
		array[6] = grid3;
		array[7] = scrollView;
		array[8] = grid4;
		array[9] = verifyTransaction;
		object service;
		xamlServiceProvider13.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, verifyTransaction));
		xamlServiceProvider13.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider13.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(83, 41)));
		object converter = staticResourceExtension5.ProvideValue(xamlServiceProvider13);
		bindingExtension2.Converter = (IValueConverter)converter;
		bindingExtension2.Path = "IsVisibleCodeEmail";
		bindingExtension2.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleCodeEmail, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleCodeEmail = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleCodeEmail")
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
		entry.SetBinding(VisualElement.IsEnabledProperty, typedBinding2);
		entry.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Numeric"));
		entry.SetValue(View.MarginProperty, new Thickness(0.0));
		entry.SetValue(Element.AutomationIdProperty, "EntryAmount-ConfirmData");
		maxLengthBehavior.SetValue(MaxLengthBehavior.MaxLengthProperty, 6);
		((ICollection<Behavior>)entry.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)maxLengthBehavior);
		stackLayout2.Children.Add(entry);
		stackLayout6.Children.Add(stackLayout2);
		stackLayout3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		stackLayout3.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		bindingExtension3.Path = "IsVisibleCodeEmail";
		bindingExtension3.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleCodeEmail, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleCodeEmail = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleCodeEmail")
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
		stackLayout3.SetBinding(VisualElement.IsVisibleProperty, typedBinding3);
		dynamicResourceExtension13.Key = "LBTVEMAIL";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(98, 41)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)entry2).SetDynamicResource(Entry.PlaceholderProperty, dynamicResource13.Key);
		bindingExtension4.Path = "CodeVerificationEmail";
		bindingExtension4.TypedBinding = new TypedBinding<VerifyTransactionViewModel, string>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.CodeVerificationEmail, true) : default((string, bool)), (VerifyTransactionViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.CodeVerificationEmail = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "CodeVerificationEmail")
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
		entry2.SetBinding(Entry.TextProperty, typedBinding4);
		staticResourceExtension2.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension6 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 10];
		array2[0] = bindingExtension5;
		array2[1] = entry2;
		array2[2] = stackLayout3;
		array2[3] = stackLayout6;
		array2[4] = grid2;
		array2[5] = border;
		array2[6] = grid3;
		array2[7] = scrollView;
		array2[8] = grid4;
		array2[9] = verifyTransaction;
		object service2;
		xamlServiceProvider15.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, verifyTransaction));
		xamlServiceProvider15.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider15.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(100, 41)));
		object converter2 = staticResourceExtension6.ProvideValue(xamlServiceProvider15);
		bindingExtension5.Converter = (IValueConverter)converter2;
		bindingExtension5.Path = "IsVisibleSecretUser";
		bindingExtension5.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleSecretUser, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleSecretUser = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleSecretUser")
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
		entry2.SetBinding(VisualElement.IsEnabledProperty, typedBinding5);
		entry2.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Numeric"));
		entry2.SetValue(View.MarginProperty, new Thickness(0.0));
		entry2.SetValue(Element.AutomationIdProperty, "EntryAmount-ConfirmData");
		maxLengthBehavior2.SetValue(MaxLengthBehavior.MaxLengthProperty, 6);
		((ICollection<Behavior>)entry2.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)maxLengthBehavior2);
		stackLayout3.Children.Add(entry2);
		stackLayout6.Children.Add(stackLayout3);
		stackLayout4.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		stackLayout4.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		bindingExtension6.Path = "IsVisibleSecretUser";
		bindingExtension6.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleSecretUser, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleSecretUser = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleSecretUser")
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
		stackLayout4.SetBinding(VisualElement.IsVisibleProperty, typedBinding6);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		entry3.SetValue(Grid.ColumnProperty, 0);
		entry3.SetValue(View.MarginProperty, new Thickness(0.0));
		bindingExtension7.Path = "SecretUser";
		bindingExtension7.TypedBinding = new TypedBinding<VerifyTransactionViewModel, string>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.SecretUser, true) : default((string, bool)), (VerifyTransactionViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.SecretUser = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "SecretUser")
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
		entry3.SetBinding(Entry.TextProperty, typedBinding7);
		staticResourceExtension3.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension7 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 11];
		array3[0] = bindingExtension8;
		array3[1] = entry3;
		array3[2] = grid;
		array3[3] = stackLayout4;
		array3[4] = stackLayout6;
		array3[5] = grid2;
		array3[6] = border;
		array3[7] = grid3;
		array3[8] = scrollView;
		array3[9] = grid4;
		array3[10] = verifyTransaction;
		object service3;
		xamlServiceProvider16.Add(typeFromHandle3, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[12]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope
		}, verifyTransaction));
		xamlServiceProvider16.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider16.Add(typeof(IRootObjectProvider), service3);
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(122, 41)));
		object converter3 = staticResourceExtension7.ProvideValue(xamlServiceProvider16);
		bindingExtension8.Converter = (IValueConverter)converter3;
		bindingExtension8.Path = "IsVisibleShowSecretUser";
		bindingExtension8.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleShowSecretUser, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleShowSecretUser = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleShowSecretUser")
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
		entry3.SetBinding(Entry.IsPasswordProperty, typedBinding8);
		entry3.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Default"));
		dynamicResourceExtension14.Key = "LBTEP";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(124, 41)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)entry3).SetDynamicResource(Entry.PlaceholderProperty, dynamicResource14.Key);
		entry3.SetValue(Element.AutomationIdProperty, "EntryPassword-Login");
		grid.Children.Add(entry3);
		button.SetValue(Grid.ColumnProperty, 1);
		button.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		bindingExtension9.Path = "IconShowSecret";
		bindingExtension9.TypedBinding = new TypedBinding<VerifyTransactionViewModel, string>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IconShowSecret, true) : default((string, bool)), (VerifyTransactionViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IconShowSecret = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IconShowSecret")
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
		button.SetBinding(Button.TextProperty, typedBinding9);
		button.SetValue(Button.FontSizeProperty, 20.0);
		button.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		button.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		button.SetValue(View.MarginProperty, new Thickness(0.0));
		button.SetValue(Button.FontAutoScalingEnabledProperty, false);
		bindingExtension10.Path = "ShowSecretUserCommand";
		bindingExtension10.TypedBinding = new TypedBinding<VerifyTransactionViewModel, ICommand>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.ShowSecretUserCommand, true) : default((ICommand, bool)), null, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "ShowSecretUserCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding10);
		dynamicResourceExtension15.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(136, 41)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextColorProperty, dynamicResource15.Key);
		button.SetValue(Button.FontFamilyProperty, "FALight");
		grid.Children.Add(button);
		stackLayout4.Children.Add(grid);
		stackLayout6.Children.Add(stackLayout4);
		dynamicResourceExtension16.Key = "LBTNOOTP";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(142, 33)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource16.Key);
		bindingExtension11.Path = "IsVisibleWaitForResendSection";
		bindingExtension11.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleWaitForResendSection, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleWaitForResendSection = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleWaitForResendSection")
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
		label6.SetBinding(VisualElement.IsVisibleProperty, typedBinding11);
		dynamicResourceExtension17.Key = "Default60";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(144, 33)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource17.Key);
		label6.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label6.SetValue(Element.AutomationIdProperty, "LblWithoutCode-ConfirmData");
		stackLayout6.Children.Add(label6);
		stackLayout5.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		bindingExtension12.Path = "IsVisibleWaitForResendSection";
		bindingExtension12.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleWaitForResendSection, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleWaitForResendSection = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleWaitForResendSection")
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
		stackLayout5.SetBinding(VisualElement.IsVisibleProperty, typedBinding12);
		bindingExtension13.Path = "IsVisibleCounter";
		bindingExtension13.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleCounter, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleCounter = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleCounter")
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
		label7.SetBinding(VisualElement.IsVisibleProperty, typedBinding13);
		label7.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label7.SetValue(Element.AutomationIdProperty, "LblRetryCode-ConfirmData");
		dynamicResourceExtension18.Key = "LBTWOTP";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(158, 49)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextProperty, dynamicResource18.Key);
		span.SetValue(Span.FontSizeProperty, 12.0);
		dynamicResourceExtension19.Key = "Default60";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(160, 49)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextColorProperty, dynamicResource19.Key);
		formattedString.Spans.Add(span);
		bindingExtension14.Path = "WaitTimerText";
		bindingExtension14.TypedBinding = new TypedBinding<VerifyTransactionViewModel, string>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.WaitTimerText, true) : default((string, bool)), (VerifyTransactionViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.WaitTimerText = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "WaitTimerText")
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
		span2.SetBinding(Span.TextProperty, typedBinding14);
		span2.SetValue(Span.FontSizeProperty, 12.0);
		span2.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension20.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(165, 49)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextColorProperty, dynamicResource20.Key);
		formattedString.Spans.Add(span2);
		label7.SetValue(Label.FormattedTextProperty, formattedString);
		stackLayout5.Children.Add(label7);
		staticResourceExtension4.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension8 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IProvideValueTarget);
		object[] array4 = new object[0 + 10];
		array4[0] = bindingExtension15;
		array4[1] = label8;
		array4[2] = stackLayout5;
		array4[3] = stackLayout6;
		array4[4] = grid2;
		array4[5] = border;
		array4[6] = grid3;
		array4[7] = scrollView;
		array4[8] = grid4;
		array4[9] = verifyTransaction;
		object service4;
		xamlServiceProvider24.Add(typeFromHandle4, service4 = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, verifyTransaction));
		xamlServiceProvider24.Add(typeof(IReferenceProvider), service4);
		xamlServiceProvider24.Add(typeof(IRootObjectProvider), service4);
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(171, 37)));
		object converter4 = staticResourceExtension8.ProvideValue(xamlServiceProvider24);
		bindingExtension15.Converter = (IValueConverter)converter4;
		bindingExtension15.Path = "IsVisibleCounter";
		bindingExtension15.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleCounter, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleCounter = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "IsVisibleCounter")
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
		label8.SetBinding(VisualElement.IsVisibleProperty, typedBinding15);
		label8.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		label8.SetValue(Element.AutomationIdProperty, "LblRetryCode-ConfirmData");
		span3.SetValue(Span.TextProperty, "");
		span3.SetValue(Span.FontSizeProperty, 12.0);
		dynamicResourceExtension21.Key = "Default60";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(179, 49)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)span3).SetDynamicResource(Span.TextColorProperty, dynamicResource21.Key);
		formattedString2.Spans.Add(span3);
		dynamicResourceExtension22.Key = "LBTROTP";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(181, 49)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)span4).SetDynamicResource(Span.TextProperty, dynamicResource22.Key);
		span4.SetValue(Span.FontSizeProperty, 12.0);
		span4.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension23.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(184, 49)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)span4).SetDynamicResource(Span.TextColorProperty, dynamicResource23.Key);
		formattedString2.Spans.Add(span4);
		label8.SetValue(Label.FormattedTextProperty, formattedString2);
		tapGestureRecognizer.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
		bindingExtension16.Path = "ResendCodeCommand";
		bindingExtension16.TypedBinding = new TypedBinding<VerifyTransactionViewModel, IAsyncRelayCommand>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.ResendCodeCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "ResendCodeCommand")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding16);
		label8.GestureRecognizers.Add(tapGestureRecognizer);
		stackLayout5.Children.Add(label8);
		stackLayout6.Children.Add(stackLayout5);
		grid2.Children.Add(stackLayout6);
		stackLayout7.SetValue(Grid.RowProperty, 2);
		stackLayout7.SetValue(View.MarginProperty, new Thickness(0.0));
		stackLayout7.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout7.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		bindingExtension17.Path = "EnableContinueBtn";
		bindingExtension17.TypedBinding = new TypedBinding<VerifyTransactionViewModel, bool>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.EnableContinueBtn, true) : default((bool, bool)), (VerifyTransactionViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.EnableContinueBtn = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "EnableContinueBtn")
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
		button2.SetBinding(VisualElement.IsEnabledProperty, typedBinding17);
		dynamicResourceExtension24.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(204, 38)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider28);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource24.Key);
		bindingExtension18.Path = "ContinueCommand";
		bindingExtension18.TypedBinding = new TypedBinding<VerifyTransactionViewModel, IAsyncRelayCommand>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "ContinueCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding18);
		bindingExtension19.Path = "ContinueBtnText";
		bindingExtension19.TypedBinding = new TypedBinding<VerifyTransactionViewModel, string>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.ContinueBtnText, true) : default((string, bool)), (VerifyTransactionViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ContinueBtnText = P_1;
			}
		}, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "ContinueBtnText")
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
		button2.SetBinding(Button.TextProperty, typedBinding19);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnContinue-ConfirmData");
		stackLayout7.Children.Add(button2);
		dynamicResourceExtension25.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(211, 38)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider29);
		((IDynamicResourceHandler)button3).SetDynamicResource(VisualElement.StyleProperty, dynamicResource25.Key);
		dynamicResourceExtension26.Key = "BNTCL";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(212, 38)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider30);
		((IDynamicResourceHandler)button3).SetDynamicResource(Button.TextProperty, dynamicResource26.Key);
		bindingExtension20.Path = "CancelCommand";
		bindingExtension20.TypedBinding = new TypedBinding<VerifyTransactionViewModel, IAsyncRelayCommand>((VerifyTransactionViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<VerifyTransactionViewModel, object>, string>[1]
		{
			new Tuple<Func<VerifyTransactionViewModel, object>, string>((VerifyTransactionViewModel P_0) => P_0, "CancelCommand")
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
		button3.SetBinding(Button.CommandProperty, typedBinding20);
		button3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button3.SetValue(Element.AutomationIdProperty, "BtnCancel-ConfirmData");
		stackLayout7.Children.Add(button3);
		grid2.Children.Add(stackLayout7);
		border.SetValue(Border.ContentProperty, grid2);
		grid3.Children.Add(border);
		scrollView.Content = grid3;
		grid4.Children.Add(scrollView);
		verifyTransaction.SetValue(ContentPage.ContentProperty, grid4);
	}
}
