using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Controls.Label;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls;

[XamlFilePath("Controls/Badge.xaml")]
public class Badge : ContentView
{
	public static readonly BindableProperty AutoHideProperty = BindableProperty.Create("AutoHide", typeof(bool), typeof(Badge), true, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetVisibility();
	});

	public static readonly BindableProperty SizeProperty = BindableProperty.Create("Size", typeof(double), typeof(Badge), 30.0, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetControl();
	});

	public static readonly BindableProperty BorderSizeProperty = BindableProperty.Create("BorderSize", typeof(double), typeof(Badge), 0.0, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetControl();
	});

	public static readonly BindableProperty IsSelectableProperty = BindableProperty.Create("IsSelectable", typeof(bool), typeof(Badge), false);

	public static readonly BindableProperty IsSelectedProperty = BindableProperty.Create("IsSelected", typeof(bool), typeof(Badge), false, BindingMode.TwoWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetSelectionColors();
	});

	public new static readonly BindableProperty BackgroundColorProperty = BindableProperty.Create("BackgroundColor", typeof(Color), typeof(Badge), null, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetSelectionColors();
	});

	public static readonly BindableProperty SelectedBackgroundColorProperty = BindableProperty.Create("SelectedBackgroundColor", typeof(Color), typeof(Badge), null, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetSelectionColors();
	});

	public static readonly BindableProperty BorderColorProperty = BindableProperty.Create("BorderColor", typeof(Color), typeof(Badge), null, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetSelectionColors();
	});

	public static readonly BindableProperty SelectedBorderColorProperty = BindableProperty.Create("SelectedBorderColor", typeof(Color), typeof(Badge), null, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetSelectionColors();
	});

	public static readonly BindableProperty BorderPaddingProperty = BindableProperty.Create("BorderPadding", typeof(Thickness), typeof(Badge), new Thickness(5.0, 5.0));

	public static readonly BindableProperty TextProperty = BindableProperty.Create("Text", typeof(string), typeof(Badge), null, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetVisibility();
	});

	public static readonly BindableProperty TextColorProperty = BindableProperty.Create("TextColor", typeof(Color), typeof(Badge), null, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetSelectionColors();
	});

	public static readonly BindableProperty SelectedTextColorProperty = BindableProperty.Create("SelectedTextColor", typeof(Color), typeof(Badge), null, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetSelectionColors();
	});

	public static readonly BindableProperty FontFamilyProperty = BindableProperty.Create("FontFamily", typeof(string), typeof(Badge));

	public static readonly BindableProperty FontSizeProperty = BindableProperty.Create("FontSize", typeof(double), typeof(Badge), 11.0);

	public static readonly BindableProperty TextTranslationYProperty = BindableProperty.Create("TextTranslationY", typeof(double), typeof(Badge), 0.0);

	public static readonly BindableProperty AutoHeightSizeProperty = BindableProperty.Create("AutoHeightSize", typeof(bool), typeof(Badge), true, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetVisibility();
	});

	public static readonly BindableProperty HeightSizeProperty = BindableProperty.Create("HeightSize", typeof(double), typeof(Badge), 0.0, BindingMode.OneWay, null, (BindableObject b, object o, object n) =>
	{
		((Badge)b).SetControl();
	});

	public static readonly BindableProperty CommandProperty = BindableProperty.Create("Command", typeof(ICommand), typeof(Badge));

	public static readonly BindableProperty CommandParameterProperty = BindableProperty.Create("CommandParameter", typeof(object), typeof(Badge));

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private ContentView root;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Grid container;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private BoxView border;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Border indicator;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private MinWidthLabel label;

	public bool AutoHide
	{
		get
		{
			return (bool)GetValue(AutoHideProperty);
		}
		set
		{
			SetValue(AutoHideProperty, value);
		}
	}

	public double Size
	{
		get
		{
			return (double)GetValue(SizeProperty);
		}
		set
		{
			SetValue(SizeProperty, value);
		}
	}

	public double BorderSize
	{
		get
		{
			return (double)GetValue(BorderSizeProperty);
		}
		set
		{
			SetValue(BorderSizeProperty, value);
		}
	}

	public bool IsSelectable
	{
		get
		{
			return (bool)GetValue(IsSelectableProperty);
		}
		set
		{
			SetValue(IsSelectableProperty, value);
		}
	}

	public bool IsSelected
	{
		get
		{
			return (bool)GetValue(IsSelectedProperty);
		}
		set
		{
			SetValue(IsSelectedProperty, value);
		}
	}

	public new Color BackgroundColor
	{
		get
		{
			return (Color)GetValue(BackgroundColorProperty);
		}
		set
		{
			SetValue(BackgroundColorProperty, value);
		}
	}

	public Color SelectedBackgroundColor
	{
		get
		{
			return (Color)GetValue(SelectedBackgroundColorProperty);
		}
		set
		{
			SetValue(SelectedBackgroundColorProperty, value);
		}
	}

	public Color BorderColor
	{
		get
		{
			return (Color)GetValue(BorderColorProperty);
		}
		set
		{
			SetValue(BorderColorProperty, value);
		}
	}

	public Color SelectedBorderColor
	{
		get
		{
			return (Color)GetValue(SelectedBorderColorProperty);
		}
		set
		{
			SetValue(SelectedBorderColorProperty, value);
		}
	}

	public Thickness BorderPadding
	{
		get
		{
			return (Thickness)GetValue(BorderPaddingProperty);
		}
		set
		{
			SetValue(BorderPaddingProperty, value);
		}
	}

	public string Text
	{
		get
		{
			return (string)GetValue(TextProperty);
		}
		set
		{
			SetValue(TextProperty, value);
		}
	}

	public Color TextColor
	{
		get
		{
			return (Color)GetValue(TextColorProperty);
		}
		set
		{
			SetValue(TextColorProperty, value);
		}
	}

	public Color SelectedTextColor
	{
		get
		{
			return (Color)GetValue(SelectedTextColorProperty);
		}
		set
		{
			SetValue(SelectedTextColorProperty, value);
		}
	}

	public string FontFamily
	{
		get
		{
			return (string)GetValue(FontFamilyProperty);
		}
		set
		{
			SetValue(FontFamilyProperty, value);
		}
	}

	public double FontSize
	{
		get
		{
			return (double)GetValue(FontSizeProperty);
		}
		set
		{
			SetValue(FontSizeProperty, value);
		}
	}

	public double TextTranslationY
	{
		get
		{
			return (double)GetValue(TextTranslationYProperty);
		}
		set
		{
			SetValue(TextTranslationYProperty, value);
		}
	}

	public bool AutoHeightSize
	{
		get
		{
			return (bool)GetValue(AutoHeightSizeProperty);
		}
		set
		{
			SetValue(AutoHeightSizeProperty, value);
		}
	}

	public double HeightSize
	{
		get
		{
			return (double)GetValue(HeightSizeProperty);
		}
		set
		{
			SetValue(HeightSizeProperty, value);
		}
	}

	public ICommand Command
	{
		get
		{
			return (ICommand)GetValue(CommandProperty);
		}
		set
		{
			SetValue(CommandProperty, value);
		}
	}

	public object CommandParameter
	{
		get
		{
			return GetValue(CommandParameterProperty);
		}
		set
		{
			SetValue(CommandParameterProperty, value);
		}
	}

	public Badge()
	{
		InitializeComponent();
		indicator.SizeChanged += OnIndicatorSizeChanged;
	}

	protected override void OnParentSet()
	{
		base.OnParentSet();
		SetControl();
		SetVisibility();
		SetSelectionColors();
	}

	private void OnBadgeTapped(object sender, TappedEventArgs e)
	{
		if (IsSelectable)
		{
			IsSelected = !IsSelected;
		}
		ExecuteCommand();
	}

	private void SetVisibility()
	{
		IsVisible = !AutoHide || (!string.IsNullOrWhiteSpace(Text) && Text.Trim() != "0");
	}

	private void SetControl()
	{
		if (indicator == null)
		{
			return;
		}
		if (Size > 0.0)
		{
			indicator.Margin = ((BorderSize > 0.0) ? new Thickness(BorderSize) : new Thickness(0.0));
			indicator.StrokeShape = new RoundRectangle
			{
				CornerRadius = (float)Size / 2f
			};
			HeightSize = (AutoHeightSize ? Size : HeightSize);
			label.WidthMargin = Size / 3.0;
			if (BorderSize > 0.0)
			{
				border.IsVisible = true;
				UpdateBorderSize();
			}
			else
			{
				border.IsVisible = false;
				HeightRequest = -1.0;
				WidthRequest = -1.0;
			}
		}
		else
		{
			border.IsVisible = false;
			HeightRequest = -1.0;
			WidthRequest = -1.0;
		}
	}

	private void UpdateBorderSize()
	{
		if (indicator != null && border != null && !(BorderSize <= 0.0))
		{
			double num = ((indicator.Width > 0.0) ? indicator.Width : Size);
			double num2 = ((indicator.Height > 0.0) ? indicator.Height : HeightSize);
			border.WidthRequest = num + BorderSize * 2.0;
			border.HeightRequest = num2 + BorderSize * 2.0;
			border.CornerRadius = border.HeightRequest / 2.0;
			WidthRequest = border.WidthRequest;
			HeightRequest = border.HeightRequest;
		}
	}

	private void OnIndicatorSizeChanged(object sender, EventArgs e)
	{
		if (!(BorderSize <= 0.0))
		{
			UpdateBorderSize();
		}
	}

	private void SetSelectionColors()
	{
		if (indicator != null)
		{
			indicator.BackgroundColor = ((IsSelected && SelectedBackgroundColor != null) ? SelectedBackgroundColor : BackgroundColor);
			border.Color = ((IsSelected && SelectedBorderColor != null) ? SelectedBorderColor : BorderColor);
			label.TextColor = ((IsSelected && SelectedTextColor != null) ? SelectedTextColor : TextColor);
		}
	}

	private void ExecuteCommand()
	{
		if (Command != null)
		{
			object obj = CommandParameter ?? BindingContext;
			if (Command.CanExecute(obj))
			{
				Command.Execute(obj);
			}
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("root")]
	[MemberNotNull("container")]
	[MemberNotNull("border")]
	[MemberNotNull("indicator")]
	[MemberNotNull("label")]
	private void InitializeComponent()
	{
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		ReferenceExtension referenceExtension = new ReferenceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		BoxView boxView = new BoxView();
		ReferenceExtension referenceExtension2 = new ReferenceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		ReferenceExtension referenceExtension3 = new ReferenceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		ReferenceExtension referenceExtension4 = new ReferenceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		ReferenceExtension referenceExtension5 = new ReferenceExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		ReferenceExtension referenceExtension6 = new ReferenceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		ReferenceExtension referenceExtension7 = new ReferenceExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		ReferenceExtension referenceExtension8 = new ReferenceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		ReferenceExtension referenceExtension9 = new ReferenceExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		MinWidthLabel minWidthLabel = new MinWidthLabel();
		Border border = new Border();
		Grid grid = new Grid();
		Badge badge;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(badge = this) ?? new NameScope());
		NameScope.SetNameScope(badge, nameScope);
		((INameScope)nameScope).RegisterName("root", (object)badge);
		if (badge.StyleId == null)
		{
			badge.StyleId = "root";
		}
		grid.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("container", (object)grid);
		if (grid.StyleId == null)
		{
			grid.StyleId = "container";
		}
		tapGestureRecognizer.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("border", (object)boxView);
		if (boxView.StyleId == null)
		{
			boxView.StyleId = "border";
		}
		border.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("indicator", (object)border);
		if (border.StyleId == null)
		{
			border.StyleId = "indicator";
		}
		minWidthLabel.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("label", (object)minWidthLabel);
		if (minWidthLabel.StyleId == null)
		{
			minWidthLabel.StyleId = "label";
		}
		root = badge;
		container = grid;
		this.border = boxView;
		indicator = border;
		label = minWidthLabel;
		grid.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		grid.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		tapGestureRecognizer.Tapped += badge.OnBadgeTapped;
		grid.GestureRecognizers.Add(tapGestureRecognizer);
		boxView.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("False"));
		boxView.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		boxView.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		referenceExtension.Name = "root";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 4];
		array[0] = bindingExtension;
		array[1] = boxView;
		array[2] = grid;
		array[3] = badge;
		object service;
		xamlServiceProvider.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[5] { nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider.Add(typeof(IRootObjectProvider), service);
		object source = ((IMarkupExtension)referenceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		bindingExtension.Source = source;
		bindingExtension.Path = "BorderColor";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
		xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider2.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver, typeof(Badge).Assembly));
		BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider2);
		boxView.SetBinding(BoxView.ColorProperty, binding);
		grid.Children.Add(boxView);
		referenceExtension2.Name = "root";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 4];
		array2[0] = bindingExtension2;
		array2[1] = border;
		array2[2] = grid;
		array2[3] = badge;
		object service2;
		xamlServiceProvider3.Add(typeFromHandle3, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[5] { nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider3.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider3.Add(typeof(IRootObjectProvider), service2);
		object source2 = ((IMarkupExtension)referenceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider3);
		bindingExtension2.Source = source2;
		bindingExtension2.Path = "HeightSize";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
		xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver2.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider4.Add(typeFromHandle4, new XamlTypeResolver(xmlNamespaceResolver2, typeof(Badge).Assembly));
		BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider4);
		border.SetBinding(VisualElement.HeightRequestProperty, binding2);
		border.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		border.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		referenceExtension3.Name = "root";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		Type? typeFromHandle5 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 4];
		array3[0] = bindingExtension3;
		array3[1] = border;
		array3[2] = grid;
		array3[3] = badge;
		object service3;
		xamlServiceProvider5.Add(typeFromHandle5, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[5] { nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider5.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider5.Add(typeof(IRootObjectProvider), service3);
		object source3 = ((IMarkupExtension)referenceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider5);
		bindingExtension3.Source = source3;
		bindingExtension3.Path = "BorderPadding";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		Type? typeFromHandle6 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
		xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver3.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider6.Add(typeFromHandle6, new XamlTypeResolver(xmlNamespaceResolver3, typeof(Badge).Assembly));
		BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension3).ProvideValue((IServiceProvider)xamlServiceProvider6);
		border.SetBinding(Border.PaddingProperty, binding3);
		border.SetValue(Border.StrokeProperty, Brush.Transparent);
		referenceExtension4.Name = "root";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		Type? typeFromHandle7 = typeof(IProvideValueTarget);
		object[] array4 = new object[0 + 5];
		array4[0] = bindingExtension4;
		array4[1] = minWidthLabel;
		array4[2] = border;
		array4[3] = grid;
		array4[4] = badge;
		object service4;
		xamlServiceProvider7.Add(typeFromHandle7, service4 = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider7.Add(typeof(IReferenceProvider), service4);
		xamlServiceProvider7.Add(typeof(IRootObjectProvider), service4);
		object source4 = ((IMarkupExtension)referenceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider7);
		bindingExtension4.Source = source4;
		bindingExtension4.Path = "Size";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		Type? typeFromHandle8 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver4 = new XmlNamespaceResolver();
		xmlNamespaceResolver4.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver4.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver4.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider8.Add(typeFromHandle8, new XamlTypeResolver(xmlNamespaceResolver4, typeof(Badge).Assembly));
		BindingBase binding4 = ((IMarkupExtension<BindingBase>)bindingExtension4).ProvideValue((IServiceProvider)xamlServiceProvider8);
		minWidthLabel.SetBinding(MinWidthLabel.MinWidthProperty, binding4);
		referenceExtension5.Name = "root";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		Type? typeFromHandle9 = typeof(IProvideValueTarget);
		object[] array5 = new object[0 + 5];
		array5[0] = bindingExtension5;
		array5[1] = minWidthLabel;
		array5[2] = border;
		array5[3] = grid;
		array5[4] = badge;
		object service5;
		xamlServiceProvider9.Add(typeFromHandle9, service5 = new SimpleValueTargetProvider(array5, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider9.Add(typeof(IReferenceProvider), service5);
		xamlServiceProvider9.Add(typeof(IRootObjectProvider), service5);
		object source5 = ((IMarkupExtension)referenceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider9);
		bindingExtension5.Source = source5;
		bindingExtension5.Path = "TextTranslationY";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		Type? typeFromHandle10 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver5 = new XmlNamespaceResolver();
		xmlNamespaceResolver5.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver5.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver5.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider10.Add(typeFromHandle10, new XamlTypeResolver(xmlNamespaceResolver5, typeof(Badge).Assembly));
		BindingBase binding5 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider10);
		minWidthLabel.SetBinding(VisualElement.TranslationYProperty, binding5);
		referenceExtension6.Name = "root";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		Type? typeFromHandle11 = typeof(IProvideValueTarget);
		object[] array6 = new object[0 + 5];
		array6[0] = bindingExtension6;
		array6[1] = minWidthLabel;
		array6[2] = border;
		array6[3] = grid;
		array6[4] = badge;
		object service6;
		xamlServiceProvider11.Add(typeFromHandle11, service6 = new SimpleValueTargetProvider(array6, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider11.Add(typeof(IReferenceProvider), service6);
		xamlServiceProvider11.Add(typeof(IRootObjectProvider), service6);
		object source6 = ((IMarkupExtension)referenceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider11);
		bindingExtension6.Source = source6;
		bindingExtension6.Path = "FontSize";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		Type? typeFromHandle12 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver6 = new XmlNamespaceResolver();
		xmlNamespaceResolver6.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver6.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver6.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider12.Add(typeFromHandle12, new XamlTypeResolver(xmlNamespaceResolver6, typeof(Badge).Assembly));
		BindingBase binding6 = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider12);
		minWidthLabel.SetBinding(Microsoft.Maui.Controls.Label.FontSizeProperty, binding6);
		referenceExtension7.Name = "root";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle13 = typeof(IProvideValueTarget);
		object[] array7 = new object[0 + 5];
		array7[0] = bindingExtension7;
		array7[1] = minWidthLabel;
		array7[2] = border;
		array7[3] = grid;
		array7[4] = badge;
		object service7;
		xamlServiceProvider13.Add(typeFromHandle13, service7 = new SimpleValueTargetProvider(array7, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider13.Add(typeof(IReferenceProvider), service7);
		xamlServiceProvider13.Add(typeof(IRootObjectProvider), service7);
		object source7 = ((IMarkupExtension)referenceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider13);
		bindingExtension7.Source = source7;
		bindingExtension7.Path = "Text";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		Type? typeFromHandle14 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver7 = new XmlNamespaceResolver();
		xmlNamespaceResolver7.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver7.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver7.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider14.Add(typeFromHandle14, new XamlTypeResolver(xmlNamespaceResolver7, typeof(Badge).Assembly));
		BindingBase binding7 = ((IMarkupExtension<BindingBase>)bindingExtension7).ProvideValue((IServiceProvider)xamlServiceProvider14);
		minWidthLabel.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, binding7);
		referenceExtension8.Name = "root";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		Type? typeFromHandle15 = typeof(IProvideValueTarget);
		object[] array8 = new object[0 + 5];
		array8[0] = bindingExtension8;
		array8[1] = minWidthLabel;
		array8[2] = border;
		array8[3] = grid;
		array8[4] = badge;
		object service8;
		xamlServiceProvider15.Add(typeFromHandle15, service8 = new SimpleValueTargetProvider(array8, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider15.Add(typeof(IReferenceProvider), service8);
		xamlServiceProvider15.Add(typeof(IRootObjectProvider), service8);
		object source8 = ((IMarkupExtension)referenceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider15);
		bindingExtension8.Source = source8;
		bindingExtension8.Path = "TextColor";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		Type? typeFromHandle16 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver8 = new XmlNamespaceResolver();
		xmlNamespaceResolver8.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver8.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver8.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider16.Add(typeFromHandle16, new XamlTypeResolver(xmlNamespaceResolver8, typeof(Badge).Assembly));
		BindingBase binding8 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider16);
		minWidthLabel.SetBinding(Microsoft.Maui.Controls.Label.TextColorProperty, binding8);
		referenceExtension9.Name = "root";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		Type? typeFromHandle17 = typeof(IProvideValueTarget);
		object[] array9 = new object[0 + 5];
		array9[0] = bindingExtension9;
		array9[1] = minWidthLabel;
		array9[2] = border;
		array9[3] = grid;
		array9[4] = badge;
		object service9;
		xamlServiceProvider17.Add(typeFromHandle17, service9 = new SimpleValueTargetProvider(array9, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, badge));
		xamlServiceProvider17.Add(typeof(IReferenceProvider), service9);
		xamlServiceProvider17.Add(typeof(IRootObjectProvider), service9);
		object source9 = ((IMarkupExtension)referenceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider17);
		bindingExtension9.Source = source9;
		bindingExtension9.Path = "FontFamily";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		Type? typeFromHandle18 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver9 = new XmlNamespaceResolver();
		xmlNamespaceResolver9.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver9.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver9.Add("label", "clr-namespace:Colibri.App.Controls.Label");
		xamlServiceProvider18.Add(typeFromHandle18, new XamlTypeResolver(xmlNamespaceResolver9, typeof(Badge).Assembly));
		BindingBase binding9 = ((IMarkupExtension<BindingBase>)bindingExtension9).ProvideValue((IServiceProvider)xamlServiceProvider18);
		minWidthLabel.SetBinding(Microsoft.Maui.Controls.Label.FontFamilyProperty, binding9);
		minWidthLabel.SetValue(View.MarginProperty, new Thickness(15.0, 0.0, 0.0, 0.0));
		minWidthLabel.SetValue(Microsoft.Maui.Controls.Label.FontAttributesProperty, FontAttributes.Bold);
		minWidthLabel.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		minWidthLabel.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		minWidthLabel.SetValue(Microsoft.Maui.Controls.Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		minWidthLabel.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		border.SetValue(Border.ContentProperty, minWidthLabel);
		grid.Children.Add(border);
		badge.SetValue(ContentView.ContentProperty, grid);
	}
}
