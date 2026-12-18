using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using Colibri.App.Controls.DSystem.Contents;
using Colibri.App.Helpers;
using Colibri.App.Models;
using Colibri.Models.Models.Movements;
using Colibri.Models.Models.Products;
using Microsoft.Maui;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls.Label;

[XamlFilePath("Controls/Label/BalanceLabel.xaml")]
public class BalanceLabel : ContentView
{
	public static readonly BindableProperty IsExitProperty = BindableProperty.Create("IsExit", typeof(bool), typeof(BalanceLabel), false, BindingMode.OneWay, null, OnUIPropertyChanged);

	public static readonly BindableProperty BalanceValueProperty = BindableProperty.Create("BalanceValue", typeof(decimal), typeof(BalanceLabel), 0m, BindingMode.OneWay, null, OnUIPropertyChanged);

	public static readonly BindableProperty StatusBalanceProperty = BindableProperty.Create("StatusBalance", typeof(Status), typeof(BalanceLabel), null, BindingMode.OneWay, null, OnUIPropertyChanged);

	public static readonly BindableProperty DefaultFontProperty = BindableProperty.Create("DefaultFont", typeof(bool), typeof(BalanceLabel), false, BindingMode.OneWay, null, OnUIPropertyChanged);

	public static readonly BindableProperty CurrencyProperty = BindableProperty.Create("Currency", typeof(Currency), typeof(BalanceLabel), null, BindingMode.OneWay, null, OnUIPropertyChanged);

	public static readonly BindableProperty AllowsClarificationProperty = BindableProperty.Create("AllowsClarification", typeof(bool), typeof(BalanceLabel), true, BindingMode.OneWay, null, OnUIPropertyChanged);

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Span lblSign;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label lblCurrrencySymbol;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Span lblBalance;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label lblCurrency;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label lblStatusDescription;

	public bool IsExit
	{
		get
		{
			return (bool)GetValue(IsExitProperty);
		}
		set
		{
			SetValue(IsExitProperty, value);
		}
	}

	public decimal BalanceValue
	{
		get
		{
			return (decimal)GetValue(BalanceValueProperty);
		}
		set
		{
			SetValue(BalanceValueProperty, value);
		}
	}

	public Status StatusBalance
	{
		get
		{
			return (Status)GetValue(StatusBalanceProperty);
		}
		set
		{
			SetValue(StatusBalanceProperty, value);
		}
	}

	public bool DefaultFont
	{
		get
		{
			return (bool)GetValue(DefaultFontProperty);
		}
		set
		{
			SetValue(DefaultFontProperty, value);
		}
	}

	public Currency Currency
	{
		get
		{
			return (Currency)GetValue(CurrencyProperty);
		}
		set
		{
			SetValue(CurrencyProperty, value);
		}
	}

	public bool AllowsClarification
	{
		get
		{
			return (bool)GetValue(AllowsClarificationProperty);
		}
		set
		{
			SetValue(AllowsClarificationProperty, value);
		}
	}

	public BalanceLabel()
	{
		InitializeComponent();
	}

	private static void OnUIPropertyChanged(BindableObject bindable, object oldValue, object newValue)
	{
		BalanceLabel balanceLabel = (BalanceLabel)bindable;
		balanceLabel.UpdateUI();
	}

	private void UpdateUI()
	{
		AppTheme requestedTheme = Application.Current.RequestedTheme;
		string text = ((!IsExit) ? "-" : "+");
		lblSign.Text = text;
		lblCurrrencySymbol.Text = BxlIcons.PesoFill;
		string currencySymbol = Currency?.ISOSymbol ?? "$";
		NumberFormatInfo cultureInfoMX = CultureProvider.GetCultureInfoMX(currencySymbol);
		lblBalance.Text = BalanceValue.ToString("N2", cultureInfoMX) ?? "";
		lblSign.Text = ((!IsExit) ? "-" : "+") + "$";
		lblCurrency.Text = Currency?.ISOCode ?? "MXN";
		if (DefaultFont)
		{
			SetFontDefault(requestedTheme);
		}
		else if (StatusBalance != null && StatusBalance.Code.Equals("2"))
		{
			SetFontIfStatusInProgress(requestedTheme);
		}
		else if (!IsExit && ((StatusBalance != null && StatusBalance.Code.Equals("1")) || StatusBalance == null))
		{
			SetFontIfOutgoingBalance(requestedTheme);
		}
		else
		{
			SetFontIfIncomingBalance(requestedTheme);
		}
	}

	private void SetFontIfStatusInProgress(AppTheme currentTheme)
	{
		string colorAsHex = ((currentTheme == AppTheme.Dark) ? ColorResources.DefaultDark100.ToHex() : ColorResources.DefaultLight60.ToHex());
		Color textColor = Color.FromArgb(colorAsHex);
		lblSign.TextColor = textColor;
		lblCurrrencySymbol.TextColor = textColor;
		lblBalance.TextColor = textColor;
		lblCurrency.TextColor = textColor;
		lblStatusDescription.TextColor = textColor;
		lblSign.FontAttributes = FontAttributes.Italic;
		lblCurrrencySymbol.FontAttributes = FontAttributes.Italic;
		lblBalance.FontAttributes = FontAttributes.Italic;
		lblCurrency.FontAttributes = FontAttributes.Italic;
		lblStatusDescription.Text = (StatusBalance?.Description ?? TextResourceProvider.GetCopy("LBTIP")) ?? "";
		lblStatusDescription.IsVisible = true;
	}

	private void SetFontIfOutgoingBalance(AppTheme currentTheme)
	{
		string colorAsHex = ((currentTheme == AppTheme.Dark) ? ColorResources.DangerDark60.ToHex() : ColorResources.DangerLight50.ToHex());
		Color textColor = Color.FromArgb(colorAsHex);
		lblSign.TextColor = textColor;
		lblCurrrencySymbol.TextColor = textColor;
		lblBalance.TextColor = textColor;
		lblCurrency.TextColor = textColor;
		lblStatusDescription.IsVisible = false;
		if (AllowsClarification)
		{
			lblStatusDescription.TextColor = Color.FromArgb((currentTheme == AppTheme.Dark) ? ColorResources.DefaultDark100.ToHex() : ColorResources.PrimaryLight40.ToHex());
			lblStatusDescription.TextDecorations = TextDecorations.Underline;
			lblStatusDescription.Text = TextResourceProvider.GetCopy("LBTCF");
			lblStatusDescription.IsVisible = true;
		}
	}

	private void SetFontIfIncomingBalance(AppTheme currentTheme)
	{
		string colorAsHex;
		if (currentTheme != AppTheme.Dark)
		{
			colorAsHex = (IsExit ? ColorResources.SuccesLight50.ToHex() : ColorResources.DangerLight50.ToHex());
		}
		else
		{
			colorAsHex = (IsExit ? ColorResources.SuccesDark70.ToHex() : ColorResources.DangerDark60.ToHex());
		}
		Color textColor = Color.FromArgb(colorAsHex);
		lblSign.TextColor = textColor;
		lblCurrrencySymbol.TextColor = textColor;
		lblBalance.TextColor = textColor;
		lblCurrency.TextColor = textColor;
		lblStatusDescription.IsVisible = false;
	}

	private void SetFontDefault(AppTheme currentTheme)
	{
		string colorAsHex = ((currentTheme == AppTheme.Dark) ? ColorResources.DefaultDark90.ToHex() : ColorResources.DefaultLight90.ToHex());
		Color textColor = Color.FromArgb(colorAsHex);
		lblSign.TextColor = textColor;
		lblCurrrencySymbol.TextColor = textColor;
		lblBalance.TextColor = textColor;
		lblCurrency.TextColor = textColor;
		lblStatusDescription.IsVisible = false;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("lblSign")]
	[MemberNotNull("lblCurrrencySymbol")]
	[MemberNotNull("lblBalance")]
	[MemberNotNull("lblCurrency")]
	[MemberNotNull("lblStatusDescription")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		Span span = new Span();
		FormattedString formattedString = new FormattedString();
		Microsoft.Maui.Controls.Label label = new Microsoft.Maui.Controls.Label();
		string pesoFill = BxlIcons.PesoFill;
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		Microsoft.Maui.Controls.Label label2 = new Microsoft.Maui.Controls.Label();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Span span2 = new Span();
		FormattedString formattedString2 = new FormattedString();
		Microsoft.Maui.Controls.Label label3 = new Microsoft.Maui.Controls.Label();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Microsoft.Maui.Controls.Label label4 = new Microsoft.Maui.Controls.Label();
		HorizontalStackLayout horizontalStackLayout = new HorizontalStackLayout();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Microsoft.Maui.Controls.Label label5 = new Microsoft.Maui.Controls.Label();
		Grid grid = new Grid();
		BalanceLabel balanceLabel;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(balanceLabel = this) ?? new NameScope());
		NameScope.SetNameScope(balanceLabel, nameScope);
		grid.transientNamescope = nameScope;
		horizontalStackLayout.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("lblSign", (object)span);
		if (span.StyleId == null)
		{
			span.StyleId = "lblSign";
		}
		label2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("lblCurrrencySymbol", (object)label2);
		if (label2.StyleId == null)
		{
			label2.StyleId = "lblCurrrencySymbol";
		}
		label3.transientNamescope = nameScope;
		formattedString2.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("lblBalance", (object)span2);
		if (span2.StyleId == null)
		{
			span2.StyleId = "lblBalance";
		}
		label4.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("lblCurrency", (object)label4);
		if (label4.StyleId == null)
		{
			label4.StyleId = "lblCurrency";
		}
		label5.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("lblStatusDescription", (object)label5);
		if (label5.StyleId == null)
		{
			label5.StyleId = "lblStatusDescription";
		}
		lblSign = span;
		lblCurrrencySymbol = label2;
		lblBalance = span2;
		lblCurrency = label4;
		lblStatusDescription = label5;
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto)));
		horizontalStackLayout.SetValue(Grid.RowProperty, 0);
		label.SetValue(Microsoft.Maui.Controls.Label.TextProperty, "");
		dynamicResourceExtension.Key = "Default80";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(12, 20)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)label).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource.Key);
		label.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 18.0);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		span.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString.Spans.Add(span);
		label.SetValue(Microsoft.Maui.Controls.Label.FormattedTextProperty, formattedString);
		horizontalStackLayout.Children.Add(label);
		label2.SetValue(Microsoft.Maui.Controls.Label.TextProperty, pesoFill);
		label2.SetValue(Microsoft.Maui.Controls.Label.FontFamilyProperty, "BroxelIcons");
		dynamicResourceExtension2.Key = "Default80";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 20)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label2).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource2.Key);
		label2.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 18.0);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("False"));
		horizontalStackLayout.Children.Add(label2);
		label3.SetValue(Microsoft.Maui.Controls.Label.TextProperty, "0.00");
		label3.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 18.0);
		label3.SetValue(Microsoft.Maui.Controls.Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		dynamicResourceExtension3.Key = "Default80";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(34, 20)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label3).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource3.Key);
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		span2.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		formattedString2.Spans.Add(span2);
		label3.SetValue(Microsoft.Maui.Controls.Label.FormattedTextProperty, formattedString2);
		horizontalStackLayout.Children.Add(label3);
		label4.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 14.0);
		label4.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label4.SetValue(View.MarginProperty, new Thickness(5.0, 0.0, 0.0, 0.0));
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(48, 20)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label4).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource4.Key);
		horizontalStackLayout.Children.Add(label4);
		grid.Children.Add(horizontalStackLayout);
		label5.SetValue(Grid.RowProperty, 1);
		label5.SetValue(View.MarginProperty, new Thickness(0.0));
		label5.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 12.0);
		dynamicResourceExtension5.Key = "Default80";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(55, 16)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label5).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource5.Key);
		label5.SetValue(View.VerticalOptionsProperty, LayoutOptions.CenterAndExpand);
		label5.SetValue(View.HorizontalOptionsProperty, LayoutOptions.EndAndExpand);
		grid.Children.Add(label5);
		balanceLabel.SetValue(ContentView.ContentProperty, grid);
	}
}
