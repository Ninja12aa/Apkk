using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Models.Enums;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls.Button;

[XamlFilePath("Controls/Button/IconTextButton.xaml")]
public class IconTextButton : ContentView
{
	public static readonly BindableProperty TextProperty = BindableProperty.Create("Text", typeof(string), typeof(IconTextButton), string.Empty);

	public static readonly BindableProperty ImageSourceProperty = BindableProperty.Create("ImageSource", typeof(ImageSource), typeof(IconTextButton), null, BindingMode.OneWay, null, OnImagePropertiesChanged);

	public static readonly BindableProperty GlyphProperty = BindableProperty.Create("Glyph", typeof(string), typeof(IconTextButton), null, BindingMode.OneWay, null, OnImagePropertiesChanged);

	public static readonly BindableProperty GlyphFontFamilyProperty = BindableProperty.Create("GlyphFontFamily", typeof(string), typeof(IconTextButton), null, BindingMode.OneWay, null, OnImagePropertiesChanged);

	public static readonly BindableProperty GlyphColorProperty = BindableProperty.Create("GlyphColor", typeof(Color), typeof(IconTextButton), Colors.Black, BindingMode.OneWay, null, OnImagePropertiesChanged);

	public static readonly BindableProperty CommandProperty = BindableProperty.Create("Command", typeof(ICommand), typeof(IconTextButton));

	public static readonly BindableProperty CommandParameterProperty = BindableProperty.Create("CommandParameter", typeof(object), typeof(IconTextButton));

	public static readonly BindableProperty ImageSizeProperty = BindableProperty.Create("ImageSize", typeof(double), typeof(IconTextButton), 40.0, BindingMode.OneWay, null, OnImagePropertiesChanged);

	public static readonly BindableProperty FontSizeProperty = BindableProperty.Create("FontSize", typeof(double), typeof(IconTextButton), 14.0);

	public static readonly BindableProperty FontFamilyProperty = BindableProperty.Create("FontFamily", typeof(string), typeof(IconTextButton));

	public static readonly BindableProperty FontAttributesProperty = BindableProperty.Create("FontAttributes", typeof(FontAttributes), typeof(IconTextButton), FontAttributes.None);

	public static readonly BindableProperty TextColorProperty = BindableProperty.Create("TextColor", typeof(Color), typeof(IconTextButton), Colors.Black);

	public new static readonly BindableProperty BackgroundColorProperty = BindableProperty.Create("BackgroundColor", typeof(Color), typeof(IconTextButton), Colors.Transparent);

	public static readonly BindableProperty BorderThicknessProperty = BindableProperty.Create("BorderThickness", typeof(double), typeof(IconTextButton), 1.0);

	public static readonly BindableProperty BorderColorProperty = BindableProperty.Create("BorderColor", typeof(Color), typeof(IconTextButton), Colors.Gray);

	public static readonly BindableProperty CornerRadiusProperty = BindableProperty.Create("CornerRadius", typeof(CornerRadius), typeof(IconTextButton), new CornerRadius(8.0));

	public static readonly BindableProperty SpacingProperty = BindableProperty.Create("Spacing", typeof(double), typeof(IconTextButton), 8.0);

	public static readonly BindableProperty ImagePositionProperty = BindableProperty.Create("ImagePosition", typeof(ImagePosition), typeof(IconTextButton), ImagePosition.Top, BindingMode.OneWay, null, OnImagePositionChanged);

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private ContentView root;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Grid mainContainer;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private VerticalStackLayout topLayout;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private HorizontalStackLayout leftLayout;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private HorizontalStackLayout rightLayout;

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

	public ImageSource ImageSource
	{
		get
		{
			return (ImageSource)GetValue(ImageSourceProperty);
		}
		set
		{
			SetValue(ImageSourceProperty, value);
		}
	}

	public string Glyph
	{
		get
		{
			return (string)GetValue(GlyphProperty);
		}
		set
		{
			SetValue(GlyphProperty, value);
		}
	}

	public string GlyphFontFamily
	{
		get
		{
			return (string)GetValue(GlyphFontFamilyProperty);
		}
		set
		{
			SetValue(GlyphFontFamilyProperty, value);
		}
	}

	public Color GlyphColor
	{
		get
		{
			return (Color)GetValue(GlyphColorProperty);
		}
		set
		{
			SetValue(GlyphColorProperty, value);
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

	public double ImageSize
	{
		get
		{
			return (double)GetValue(ImageSizeProperty);
		}
		set
		{
			SetValue(ImageSizeProperty, value);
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

	public FontAttributes FontAttributes
	{
		get
		{
			return (FontAttributes)GetValue(FontAttributesProperty);
		}
		set
		{
			SetValue(FontAttributesProperty, value);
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

	public double BorderThickness
	{
		get
		{
			return (double)GetValue(BorderThicknessProperty);
		}
		set
		{
			SetValue(BorderThicknessProperty, value);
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

	public CornerRadius CornerRadius
	{
		get
		{
			return (CornerRadius)GetValue(CornerRadiusProperty);
		}
		set
		{
			SetValue(CornerRadiusProperty, value);
		}
	}

	public double Spacing
	{
		get
		{
			return (double)GetValue(SpacingProperty);
		}
		set
		{
			SetValue(SpacingProperty, value);
		}
	}

	public ImagePosition ImagePosition
	{
		get
		{
			return (ImagePosition)GetValue(ImagePositionProperty);
		}
		set
		{
			SetValue(ImagePositionProperty, value);
		}
	}

	public IconTextButton()
	{
		InitializeComponent();
	}

	private static void OnImagePropertiesChanged(BindableObject bindable, object oldValue, object newValue)
	{
		if (bindable is IconTextButton iconTextButton)
		{
			iconTextButton.UpdateImageSource();
		}
	}

	private static void OnImagePositionChanged(BindableObject bindable, object oldValue, object newValue)
	{
		if (bindable is IconTextButton iconTextButton)
		{
			iconTextButton.UpdateImagePosition();
		}
	}

	private void UpdateImagePosition()
	{
		topLayout.IsVisible = false;
		leftLayout.IsVisible = false;
		rightLayout.IsVisible = false;
		switch (ImagePosition)
		{
		case ImagePosition.Top:
			topLayout.IsVisible = true;
			break;
		case ImagePosition.Left:
			leftLayout.IsVisible = true;
			break;
		case ImagePosition.Right:
			rightLayout.IsVisible = true;
			break;
		}
	}

	private void UpdateImageSource()
	{
		ImageSource source = null;
		if (!string.IsNullOrEmpty(Glyph))
		{
			source = new FontImageSource
			{
				Glyph = Glyph,
				FontFamily = GlyphFontFamily,
				Color = GlyphColor,
				Size = ImageSize
			};
		}
		else if (ImageSource != null)
		{
			source = ImageSource;
		}
		foreach (IView child in topLayout.Children)
		{
			if (child is Microsoft.Maui.Controls.Image image)
			{
				image.Source = source;
			}
		}
		foreach (IView child2 in leftLayout.Children)
		{
			if (child2 is Microsoft.Maui.Controls.Image image2)
			{
				image2.Source = source;
			}
		}
		foreach (IView child3 in rightLayout.Children)
		{
			if (child3 is Microsoft.Maui.Controls.Image image3)
			{
				image3.Source = source;
			}
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("root")]
	[MemberNotNull("mainContainer")]
	[MemberNotNull("topLayout")]
	[MemberNotNull("leftLayout")]
	[MemberNotNull("rightLayout")]
	private void InitializeComponent()
	{
		ReferenceExtension referenceExtension = new ReferenceExtension();
		BindingExtension bindingExtension = new BindingExtension();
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
		RoundRectangle roundRectangle = new RoundRectangle();
		ReferenceExtension referenceExtension8 = new ReferenceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		ReferenceExtension referenceExtension9 = new ReferenceExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		ReferenceExtension referenceExtension10 = new ReferenceExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		ReferenceExtension referenceExtension11 = new ReferenceExtension();
		BindingExtension bindingExtension11 = new BindingExtension();
		ReferenceExtension referenceExtension12 = new ReferenceExtension();
		BindingExtension bindingExtension12 = new BindingExtension();
		ReferenceExtension referenceExtension13 = new ReferenceExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		Microsoft.Maui.Controls.Image image = new Microsoft.Maui.Controls.Image();
		ReferenceExtension referenceExtension14 = new ReferenceExtension();
		BindingExtension bindingExtension14 = new BindingExtension();
		ReferenceExtension referenceExtension15 = new ReferenceExtension();
		BindingExtension bindingExtension15 = new BindingExtension();
		ReferenceExtension referenceExtension16 = new ReferenceExtension();
		BindingExtension bindingExtension16 = new BindingExtension();
		ReferenceExtension referenceExtension17 = new ReferenceExtension();
		BindingExtension bindingExtension17 = new BindingExtension();
		ReferenceExtension referenceExtension18 = new ReferenceExtension();
		BindingExtension bindingExtension18 = new BindingExtension();
		Microsoft.Maui.Controls.Label label = new Microsoft.Maui.Controls.Label();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		ReferenceExtension referenceExtension19 = new ReferenceExtension();
		BindingExtension bindingExtension19 = new BindingExtension();
		ReferenceExtension referenceExtension20 = new ReferenceExtension();
		BindingExtension bindingExtension20 = new BindingExtension();
		ReferenceExtension referenceExtension21 = new ReferenceExtension();
		BindingExtension bindingExtension21 = new BindingExtension();
		ReferenceExtension referenceExtension22 = new ReferenceExtension();
		BindingExtension bindingExtension22 = new BindingExtension();
		Microsoft.Maui.Controls.Image image2 = new Microsoft.Maui.Controls.Image();
		ReferenceExtension referenceExtension23 = new ReferenceExtension();
		BindingExtension bindingExtension23 = new BindingExtension();
		ReferenceExtension referenceExtension24 = new ReferenceExtension();
		BindingExtension bindingExtension24 = new BindingExtension();
		ReferenceExtension referenceExtension25 = new ReferenceExtension();
		BindingExtension bindingExtension25 = new BindingExtension();
		ReferenceExtension referenceExtension26 = new ReferenceExtension();
		BindingExtension bindingExtension26 = new BindingExtension();
		ReferenceExtension referenceExtension27 = new ReferenceExtension();
		BindingExtension bindingExtension27 = new BindingExtension();
		Microsoft.Maui.Controls.Label label2 = new Microsoft.Maui.Controls.Label();
		HorizontalStackLayout horizontalStackLayout = new HorizontalStackLayout();
		ReferenceExtension referenceExtension28 = new ReferenceExtension();
		BindingExtension bindingExtension28 = new BindingExtension();
		ReferenceExtension referenceExtension29 = new ReferenceExtension();
		BindingExtension bindingExtension29 = new BindingExtension();
		ReferenceExtension referenceExtension30 = new ReferenceExtension();
		BindingExtension bindingExtension30 = new BindingExtension();
		ReferenceExtension referenceExtension31 = new ReferenceExtension();
		BindingExtension bindingExtension31 = new BindingExtension();
		ReferenceExtension referenceExtension32 = new ReferenceExtension();
		BindingExtension bindingExtension32 = new BindingExtension();
		ReferenceExtension referenceExtension33 = new ReferenceExtension();
		BindingExtension bindingExtension33 = new BindingExtension();
		Microsoft.Maui.Controls.Label label3 = new Microsoft.Maui.Controls.Label();
		ReferenceExtension referenceExtension34 = new ReferenceExtension();
		BindingExtension bindingExtension34 = new BindingExtension();
		ReferenceExtension referenceExtension35 = new ReferenceExtension();
		BindingExtension bindingExtension35 = new BindingExtension();
		ReferenceExtension referenceExtension36 = new ReferenceExtension();
		BindingExtension bindingExtension36 = new BindingExtension();
		Microsoft.Maui.Controls.Image image3 = new Microsoft.Maui.Controls.Image();
		HorizontalStackLayout horizontalStackLayout2 = new HorizontalStackLayout();
		Grid grid = new Grid();
		Border border = new Border();
		IconTextButton iconTextButton;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(iconTextButton = this) ?? new NameScope());
		NameScope.SetNameScope(iconTextButton, nameScope);
		((INameScope)nameScope).RegisterName("root", (object)iconTextButton);
		if (iconTextButton.StyleId == null)
		{
			iconTextButton.StyleId = "root";
		}
		border.transientNamescope = nameScope;
		roundRectangle.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("mainContainer", (object)grid);
		if (grid.StyleId == null)
		{
			grid.StyleId = "mainContainer";
		}
		verticalStackLayout.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("topLayout", (object)verticalStackLayout);
		if (verticalStackLayout.StyleId == null)
		{
			verticalStackLayout.StyleId = "topLayout";
		}
		image.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		horizontalStackLayout.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("leftLayout", (object)horizontalStackLayout);
		if (horizontalStackLayout.StyleId == null)
		{
			horizontalStackLayout.StyleId = "leftLayout";
		}
		image2.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		horizontalStackLayout2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("rightLayout", (object)horizontalStackLayout2);
		if (horizontalStackLayout2.StyleId == null)
		{
			horizontalStackLayout2.StyleId = "rightLayout";
		}
		label3.transientNamescope = nameScope;
		image3.transientNamescope = nameScope;
		root = iconTextButton;
		mainContainer = grid;
		topLayout = verticalStackLayout;
		leftLayout = horizontalStackLayout;
		rightLayout = horizontalStackLayout2;
		referenceExtension.Name = "root";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 3];
		array[0] = bindingExtension;
		array[1] = border;
		array[2] = iconTextButton;
		object service;
		xamlServiceProvider.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[4] { nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider.Add(typeof(IRootObjectProvider), service);
		object source = ((IMarkupExtension)referenceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		bindingExtension.Source = source;
		bindingExtension.Path = "BackgroundColor";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
		xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider2.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver, typeof(IconTextButton).Assembly));
		BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider2);
		border.SetBinding(VisualElement.BackgroundColorProperty, binding);
		referenceExtension2.Name = "root";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 3];
		array2[0] = bindingExtension2;
		array2[1] = border;
		array2[2] = iconTextButton;
		object service2;
		xamlServiceProvider3.Add(typeFromHandle3, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[4] { nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider3.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider3.Add(typeof(IRootObjectProvider), service2);
		object source2 = ((IMarkupExtension)referenceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider3);
		bindingExtension2.Source = source2;
		bindingExtension2.Path = "BorderThickness";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
		xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider4.Add(typeFromHandle4, new XamlTypeResolver(xmlNamespaceResolver2, typeof(IconTextButton).Assembly));
		BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider4);
		border.SetBinding(Border.StrokeThicknessProperty, binding2);
		referenceExtension3.Name = "root";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		Type? typeFromHandle5 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 3];
		array3[0] = bindingExtension3;
		array3[1] = border;
		array3[2] = iconTextButton;
		object service3;
		xamlServiceProvider5.Add(typeFromHandle5, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[4] { nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider5.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider5.Add(typeof(IRootObjectProvider), service3);
		object source3 = ((IMarkupExtension)referenceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider5);
		bindingExtension3.Source = source3;
		bindingExtension3.Path = "BorderColor";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		Type? typeFromHandle6 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
		xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider6.Add(typeFromHandle6, new XamlTypeResolver(xmlNamespaceResolver3, typeof(IconTextButton).Assembly));
		BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension3).ProvideValue((IServiceProvider)xamlServiceProvider6);
		border.SetBinding(Border.StrokeProperty, binding3);
		referenceExtension4.Name = "root";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		Type? typeFromHandle7 = typeof(IProvideValueTarget);
		object[] array4 = new object[0 + 3];
		array4[0] = bindingExtension4;
		array4[1] = border;
		array4[2] = iconTextButton;
		object service4;
		xamlServiceProvider7.Add(typeFromHandle7, service4 = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[4] { nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider7.Add(typeof(IReferenceProvider), service4);
		xamlServiceProvider7.Add(typeof(IRootObjectProvider), service4);
		object source4 = ((IMarkupExtension)referenceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider7);
		bindingExtension4.Source = source4;
		bindingExtension4.Path = "Padding";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		Type? typeFromHandle8 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver4 = new XmlNamespaceResolver();
		xmlNamespaceResolver4.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver4.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider8.Add(typeFromHandle8, new XamlTypeResolver(xmlNamespaceResolver4, typeof(IconTextButton).Assembly));
		BindingBase binding4 = ((IMarkupExtension<BindingBase>)bindingExtension4).ProvideValue((IServiceProvider)xamlServiceProvider8);
		border.SetBinding(Border.PaddingProperty, binding4);
		referenceExtension5.Name = "root";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		Type? typeFromHandle9 = typeof(IProvideValueTarget);
		object[] array5 = new object[0 + 3];
		array5[0] = bindingExtension5;
		array5[1] = border;
		array5[2] = iconTextButton;
		object service5;
		xamlServiceProvider9.Add(typeFromHandle9, service5 = new SimpleValueTargetProvider(array5, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[4] { nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider9.Add(typeof(IReferenceProvider), service5);
		xamlServiceProvider9.Add(typeof(IRootObjectProvider), service5);
		object source5 = ((IMarkupExtension)referenceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider9);
		bindingExtension5.Source = source5;
		bindingExtension5.Path = "HorizontalOptions";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		Type? typeFromHandle10 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver5 = new XmlNamespaceResolver();
		xmlNamespaceResolver5.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver5.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider10.Add(typeFromHandle10, new XamlTypeResolver(xmlNamespaceResolver5, typeof(IconTextButton).Assembly));
		BindingBase binding5 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider10);
		border.SetBinding(View.HorizontalOptionsProperty, binding5);
		referenceExtension6.Name = "root";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		Type? typeFromHandle11 = typeof(IProvideValueTarget);
		object[] array6 = new object[0 + 3];
		array6[0] = bindingExtension6;
		array6[1] = border;
		array6[2] = iconTextButton;
		object service6;
		xamlServiceProvider11.Add(typeFromHandle11, service6 = new SimpleValueTargetProvider(array6, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[4] { nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider11.Add(typeof(IReferenceProvider), service6);
		xamlServiceProvider11.Add(typeof(IRootObjectProvider), service6);
		object source6 = ((IMarkupExtension)referenceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider11);
		bindingExtension6.Source = source6;
		bindingExtension6.Path = "VerticalOptions";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		Type? typeFromHandle12 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver6 = new XmlNamespaceResolver();
		xmlNamespaceResolver6.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver6.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider12.Add(typeFromHandle12, new XamlTypeResolver(xmlNamespaceResolver6, typeof(IconTextButton).Assembly));
		BindingBase binding6 = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider12);
		border.SetBinding(View.VerticalOptionsProperty, binding6);
		referenceExtension7.Name = "root";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle13 = typeof(IProvideValueTarget);
		object[] array7 = new object[0 + 4];
		array7[0] = bindingExtension7;
		array7[1] = roundRectangle;
		array7[2] = border;
		array7[3] = iconTextButton;
		object service7;
		xamlServiceProvider13.Add(typeFromHandle13, service7 = new SimpleValueTargetProvider(array7, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[5] { nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider13.Add(typeof(IReferenceProvider), service7);
		xamlServiceProvider13.Add(typeof(IRootObjectProvider), service7);
		object source7 = ((IMarkupExtension)referenceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider13);
		bindingExtension7.Source = source7;
		bindingExtension7.Path = "CornerRadius";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		Type? typeFromHandle14 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver7 = new XmlNamespaceResolver();
		xmlNamespaceResolver7.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver7.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider14.Add(typeFromHandle14, new XamlTypeResolver(xmlNamespaceResolver7, typeof(IconTextButton).Assembly));
		BindingBase binding7 = ((IMarkupExtension<BindingBase>)bindingExtension7).ProvideValue((IServiceProvider)xamlServiceProvider14);
		roundRectangle.SetBinding(RoundRectangle.CornerRadiusProperty, binding7);
		border.SetValue(Border.StrokeShapeProperty, roundRectangle);
		referenceExtension8.Name = "root";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		Type? typeFromHandle15 = typeof(IProvideValueTarget);
		object[] array8 = new object[0 + 4];
		array8[0] = bindingExtension8;
		array8[1] = tapGestureRecognizer;
		array8[2] = border;
		array8[3] = iconTextButton;
		object service8;
		xamlServiceProvider15.Add(typeFromHandle15, service8 = new SimpleValueTargetProvider(array8, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[5] { nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider15.Add(typeof(IReferenceProvider), service8);
		xamlServiceProvider15.Add(typeof(IRootObjectProvider), service8);
		object source8 = ((IMarkupExtension)referenceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider15);
		bindingExtension8.Source = source8;
		bindingExtension8.Path = "Command";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		Type? typeFromHandle16 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver8 = new XmlNamespaceResolver();
		xmlNamespaceResolver8.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver8.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider16.Add(typeFromHandle16, new XamlTypeResolver(xmlNamespaceResolver8, typeof(IconTextButton).Assembly));
		BindingBase binding8 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider16);
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, binding8);
		referenceExtension9.Name = "root";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		Type? typeFromHandle17 = typeof(IProvideValueTarget);
		object[] array9 = new object[0 + 4];
		array9[0] = bindingExtension9;
		array9[1] = tapGestureRecognizer;
		array9[2] = border;
		array9[3] = iconTextButton;
		object service9;
		xamlServiceProvider17.Add(typeFromHandle17, service9 = new SimpleValueTargetProvider(array9, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[5] { nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider17.Add(typeof(IReferenceProvider), service9);
		xamlServiceProvider17.Add(typeof(IRootObjectProvider), service9);
		object source9 = ((IMarkupExtension)referenceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider17);
		bindingExtension9.Source = source9;
		bindingExtension9.Path = "CommandParameter";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		Type? typeFromHandle18 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver9 = new XmlNamespaceResolver();
		xmlNamespaceResolver9.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver9.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider18.Add(typeFromHandle18, new XamlTypeResolver(xmlNamespaceResolver9, typeof(IconTextButton).Assembly));
		BindingBase binding9 = ((IMarkupExtension<BindingBase>)bindingExtension9).ProvideValue((IServiceProvider)xamlServiceProvider18);
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, binding9);
		border.GestureRecognizers.Add(tapGestureRecognizer);
		referenceExtension10.Name = "root";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		Type? typeFromHandle19 = typeof(IProvideValueTarget);
		object[] array10 = new object[0 + 5];
		array10[0] = bindingExtension10;
		array10[1] = verticalStackLayout;
		array10[2] = grid;
		array10[3] = border;
		array10[4] = iconTextButton;
		object service10;
		xamlServiceProvider19.Add(typeFromHandle19, service10 = new SimpleValueTargetProvider(array10, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider19.Add(typeof(IReferenceProvider), service10);
		xamlServiceProvider19.Add(typeof(IRootObjectProvider), service10);
		object source10 = ((IMarkupExtension)referenceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider19);
		bindingExtension10.Source = source10;
		bindingExtension10.Path = "Spacing";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		Type? typeFromHandle20 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver10 = new XmlNamespaceResolver();
		xmlNamespaceResolver10.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver10.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider20.Add(typeFromHandle20, new XamlTypeResolver(xmlNamespaceResolver10, typeof(IconTextButton).Assembly));
		BindingBase binding10 = ((IMarkupExtension<BindingBase>)bindingExtension10).ProvideValue((IServiceProvider)xamlServiceProvider20);
		verticalStackLayout.SetBinding(StackBase.SpacingProperty, binding10);
		verticalStackLayout.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		referenceExtension11.Name = "root";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		Type? typeFromHandle21 = typeof(IProvideValueTarget);
		object[] array11 = new object[0 + 6];
		array11[0] = bindingExtension11;
		array11[1] = image;
		array11[2] = verticalStackLayout;
		array11[3] = grid;
		array11[4] = border;
		array11[5] = iconTextButton;
		object service11;
		xamlServiceProvider21.Add(typeFromHandle21, service11 = new SimpleValueTargetProvider(array11, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider21.Add(typeof(IReferenceProvider), service11);
		xamlServiceProvider21.Add(typeof(IRootObjectProvider), service11);
		object source11 = ((IMarkupExtension)referenceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider21);
		bindingExtension11.Source = source11;
		bindingExtension11.Path = "ImageSource";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		Type? typeFromHandle22 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver11 = new XmlNamespaceResolver();
		xmlNamespaceResolver11.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver11.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider22.Add(typeFromHandle22, new XamlTypeResolver(xmlNamespaceResolver11, typeof(IconTextButton).Assembly));
		BindingBase binding11 = ((IMarkupExtension<BindingBase>)bindingExtension11).ProvideValue((IServiceProvider)xamlServiceProvider22);
		image.SetBinding(Microsoft.Maui.Controls.Image.SourceProperty, binding11);
		referenceExtension12.Name = "root";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		Type? typeFromHandle23 = typeof(IProvideValueTarget);
		object[] array12 = new object[0 + 6];
		array12[0] = bindingExtension12;
		array12[1] = image;
		array12[2] = verticalStackLayout;
		array12[3] = grid;
		array12[4] = border;
		array12[5] = iconTextButton;
		object service12;
		xamlServiceProvider23.Add(typeFromHandle23, service12 = new SimpleValueTargetProvider(array12, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider23.Add(typeof(IReferenceProvider), service12);
		xamlServiceProvider23.Add(typeof(IRootObjectProvider), service12);
		object source12 = ((IMarkupExtension)referenceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider23);
		bindingExtension12.Source = source12;
		bindingExtension12.Path = "ImageSize";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		Type? typeFromHandle24 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver12 = new XmlNamespaceResolver();
		xmlNamespaceResolver12.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver12.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider24.Add(typeFromHandle24, new XamlTypeResolver(xmlNamespaceResolver12, typeof(IconTextButton).Assembly));
		BindingBase binding12 = ((IMarkupExtension<BindingBase>)bindingExtension12).ProvideValue((IServiceProvider)xamlServiceProvider24);
		image.SetBinding(VisualElement.WidthRequestProperty, binding12);
		referenceExtension13.Name = "root";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		Type? typeFromHandle25 = typeof(IProvideValueTarget);
		object[] array13 = new object[0 + 6];
		array13[0] = bindingExtension13;
		array13[1] = image;
		array13[2] = verticalStackLayout;
		array13[3] = grid;
		array13[4] = border;
		array13[5] = iconTextButton;
		object service13;
		xamlServiceProvider25.Add(typeFromHandle25, service13 = new SimpleValueTargetProvider(array13, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider25.Add(typeof(IReferenceProvider), service13);
		xamlServiceProvider25.Add(typeof(IRootObjectProvider), service13);
		object source13 = ((IMarkupExtension)referenceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider25);
		bindingExtension13.Source = source13;
		bindingExtension13.Path = "ImageSize";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		Type? typeFromHandle26 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver13 = new XmlNamespaceResolver();
		xmlNamespaceResolver13.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver13.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider26.Add(typeFromHandle26, new XamlTypeResolver(xmlNamespaceResolver13, typeof(IconTextButton).Assembly));
		BindingBase binding13 = ((IMarkupExtension<BindingBase>)bindingExtension13).ProvideValue((IServiceProvider)xamlServiceProvider26);
		image.SetBinding(VisualElement.HeightRequestProperty, binding13);
		image.SetValue(Microsoft.Maui.Controls.Image.AspectProperty, Aspect.AspectFit);
		image.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout.Children.Add(image);
		referenceExtension14.Name = "root";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		Type? typeFromHandle27 = typeof(IProvideValueTarget);
		object[] array14 = new object[0 + 6];
		array14[0] = bindingExtension14;
		array14[1] = label;
		array14[2] = verticalStackLayout;
		array14[3] = grid;
		array14[4] = border;
		array14[5] = iconTextButton;
		object service14;
		xamlServiceProvider27.Add(typeFromHandle27, service14 = new SimpleValueTargetProvider(array14, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider27.Add(typeof(IReferenceProvider), service14);
		xamlServiceProvider27.Add(typeof(IRootObjectProvider), service14);
		object source14 = ((IMarkupExtension)referenceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider27);
		bindingExtension14.Source = source14;
		bindingExtension14.Path = "Text";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		Type? typeFromHandle28 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver14 = new XmlNamespaceResolver();
		xmlNamespaceResolver14.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver14.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider28.Add(typeFromHandle28, new XamlTypeResolver(xmlNamespaceResolver14, typeof(IconTextButton).Assembly));
		BindingBase binding14 = ((IMarkupExtension<BindingBase>)bindingExtension14).ProvideValue((IServiceProvider)xamlServiceProvider28);
		label.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, binding14);
		referenceExtension15.Name = "root";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		Type? typeFromHandle29 = typeof(IProvideValueTarget);
		object[] array15 = new object[0 + 6];
		array15[0] = bindingExtension15;
		array15[1] = label;
		array15[2] = verticalStackLayout;
		array15[3] = grid;
		array15[4] = border;
		array15[5] = iconTextButton;
		object service15;
		xamlServiceProvider29.Add(typeFromHandle29, service15 = new SimpleValueTargetProvider(array15, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider29.Add(typeof(IReferenceProvider), service15);
		xamlServiceProvider29.Add(typeof(IRootObjectProvider), service15);
		object source15 = ((IMarkupExtension)referenceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider29);
		bindingExtension15.Source = source15;
		bindingExtension15.Path = "TextColor";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		Type? typeFromHandle30 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver15 = new XmlNamespaceResolver();
		xmlNamespaceResolver15.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver15.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider30.Add(typeFromHandle30, new XamlTypeResolver(xmlNamespaceResolver15, typeof(IconTextButton).Assembly));
		BindingBase binding15 = ((IMarkupExtension<BindingBase>)bindingExtension15).ProvideValue((IServiceProvider)xamlServiceProvider30);
		label.SetBinding(Microsoft.Maui.Controls.Label.TextColorProperty, binding15);
		referenceExtension16.Name = "root";
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		Type? typeFromHandle31 = typeof(IProvideValueTarget);
		object[] array16 = new object[0 + 6];
		array16[0] = bindingExtension16;
		array16[1] = label;
		array16[2] = verticalStackLayout;
		array16[3] = grid;
		array16[4] = border;
		array16[5] = iconTextButton;
		object service16;
		xamlServiceProvider31.Add(typeFromHandle31, service16 = new SimpleValueTargetProvider(array16, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider31.Add(typeof(IReferenceProvider), service16);
		xamlServiceProvider31.Add(typeof(IRootObjectProvider), service16);
		object source16 = ((IMarkupExtension)referenceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider31);
		bindingExtension16.Source = source16;
		bindingExtension16.Path = "FontSize";
		XamlServiceProvider xamlServiceProvider32 = new XamlServiceProvider();
		Type? typeFromHandle32 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver16 = new XmlNamespaceResolver();
		xmlNamespaceResolver16.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver16.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider32.Add(typeFromHandle32, new XamlTypeResolver(xmlNamespaceResolver16, typeof(IconTextButton).Assembly));
		BindingBase binding16 = ((IMarkupExtension<BindingBase>)bindingExtension16).ProvideValue((IServiceProvider)xamlServiceProvider32);
		label.SetBinding(Microsoft.Maui.Controls.Label.FontSizeProperty, binding16);
		referenceExtension17.Name = "root";
		XamlServiceProvider xamlServiceProvider33 = new XamlServiceProvider();
		Type? typeFromHandle33 = typeof(IProvideValueTarget);
		object[] array17 = new object[0 + 6];
		array17[0] = bindingExtension17;
		array17[1] = label;
		array17[2] = verticalStackLayout;
		array17[3] = grid;
		array17[4] = border;
		array17[5] = iconTextButton;
		object service17;
		xamlServiceProvider33.Add(typeFromHandle33, service17 = new SimpleValueTargetProvider(array17, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider33.Add(typeof(IReferenceProvider), service17);
		xamlServiceProvider33.Add(typeof(IRootObjectProvider), service17);
		object source17 = ((IMarkupExtension)referenceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider33);
		bindingExtension17.Source = source17;
		bindingExtension17.Path = "FontFamily";
		XamlServiceProvider xamlServiceProvider34 = new XamlServiceProvider();
		Type? typeFromHandle34 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver17 = new XmlNamespaceResolver();
		xmlNamespaceResolver17.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver17.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider34.Add(typeFromHandle34, new XamlTypeResolver(xmlNamespaceResolver17, typeof(IconTextButton).Assembly));
		BindingBase binding17 = ((IMarkupExtension<BindingBase>)bindingExtension17).ProvideValue((IServiceProvider)xamlServiceProvider34);
		label.SetBinding(Microsoft.Maui.Controls.Label.FontFamilyProperty, binding17);
		referenceExtension18.Name = "root";
		XamlServiceProvider xamlServiceProvider35 = new XamlServiceProvider();
		Type? typeFromHandle35 = typeof(IProvideValueTarget);
		object[] array18 = new object[0 + 6];
		array18[0] = bindingExtension18;
		array18[1] = label;
		array18[2] = verticalStackLayout;
		array18[3] = grid;
		array18[4] = border;
		array18[5] = iconTextButton;
		object service18;
		xamlServiceProvider35.Add(typeFromHandle35, service18 = new SimpleValueTargetProvider(array18, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider35.Add(typeof(IReferenceProvider), service18);
		xamlServiceProvider35.Add(typeof(IRootObjectProvider), service18);
		object source18 = ((IMarkupExtension)referenceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider35);
		bindingExtension18.Source = source18;
		bindingExtension18.Path = "FontAttributes";
		XamlServiceProvider xamlServiceProvider36 = new XamlServiceProvider();
		Type? typeFromHandle36 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver18 = new XmlNamespaceResolver();
		xmlNamespaceResolver18.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver18.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider36.Add(typeFromHandle36, new XamlTypeResolver(xmlNamespaceResolver18, typeof(IconTextButton).Assembly));
		BindingBase binding18 = ((IMarkupExtension<BindingBase>)bindingExtension18).ProvideValue((IServiceProvider)xamlServiceProvider36);
		label.SetBinding(Microsoft.Maui.Controls.Label.FontAttributesProperty, binding18);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		verticalStackLayout.Children.Add(label);
		grid.Children.Add(verticalStackLayout);
		horizontalStackLayout.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("False"));
		referenceExtension19.Name = "root";
		XamlServiceProvider xamlServiceProvider37 = new XamlServiceProvider();
		Type? typeFromHandle37 = typeof(IProvideValueTarget);
		object[] array19 = new object[0 + 5];
		array19[0] = bindingExtension19;
		array19[1] = horizontalStackLayout;
		array19[2] = grid;
		array19[3] = border;
		array19[4] = iconTextButton;
		object service19;
		xamlServiceProvider37.Add(typeFromHandle37, service19 = new SimpleValueTargetProvider(array19, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider37.Add(typeof(IReferenceProvider), service19);
		xamlServiceProvider37.Add(typeof(IRootObjectProvider), service19);
		object source19 = ((IMarkupExtension)referenceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider37);
		bindingExtension19.Source = source19;
		bindingExtension19.Path = "Spacing";
		XamlServiceProvider xamlServiceProvider38 = new XamlServiceProvider();
		Type? typeFromHandle38 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver19 = new XmlNamespaceResolver();
		xmlNamespaceResolver19.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver19.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider38.Add(typeFromHandle38, new XamlTypeResolver(xmlNamespaceResolver19, typeof(IconTextButton).Assembly));
		BindingBase binding19 = ((IMarkupExtension<BindingBase>)bindingExtension19).ProvideValue((IServiceProvider)xamlServiceProvider38);
		horizontalStackLayout.SetBinding(StackBase.SpacingProperty, binding19);
		horizontalStackLayout.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		horizontalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		referenceExtension20.Name = "root";
		XamlServiceProvider xamlServiceProvider39 = new XamlServiceProvider();
		Type? typeFromHandle39 = typeof(IProvideValueTarget);
		object[] array20 = new object[0 + 6];
		array20[0] = bindingExtension20;
		array20[1] = image2;
		array20[2] = horizontalStackLayout;
		array20[3] = grid;
		array20[4] = border;
		array20[5] = iconTextButton;
		object service20;
		xamlServiceProvider39.Add(typeFromHandle39, service20 = new SimpleValueTargetProvider(array20, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider39.Add(typeof(IReferenceProvider), service20);
		xamlServiceProvider39.Add(typeof(IRootObjectProvider), service20);
		object source20 = ((IMarkupExtension)referenceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider39);
		bindingExtension20.Source = source20;
		bindingExtension20.Path = "ImageSource";
		XamlServiceProvider xamlServiceProvider40 = new XamlServiceProvider();
		Type? typeFromHandle40 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver20 = new XmlNamespaceResolver();
		xmlNamespaceResolver20.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver20.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider40.Add(typeFromHandle40, new XamlTypeResolver(xmlNamespaceResolver20, typeof(IconTextButton).Assembly));
		BindingBase binding20 = ((IMarkupExtension<BindingBase>)bindingExtension20).ProvideValue((IServiceProvider)xamlServiceProvider40);
		image2.SetBinding(Microsoft.Maui.Controls.Image.SourceProperty, binding20);
		referenceExtension21.Name = "root";
		XamlServiceProvider xamlServiceProvider41 = new XamlServiceProvider();
		Type? typeFromHandle41 = typeof(IProvideValueTarget);
		object[] array21 = new object[0 + 6];
		array21[0] = bindingExtension21;
		array21[1] = image2;
		array21[2] = horizontalStackLayout;
		array21[3] = grid;
		array21[4] = border;
		array21[5] = iconTextButton;
		object service21;
		xamlServiceProvider41.Add(typeFromHandle41, service21 = new SimpleValueTargetProvider(array21, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider41.Add(typeof(IReferenceProvider), service21);
		xamlServiceProvider41.Add(typeof(IRootObjectProvider), service21);
		object source21 = ((IMarkupExtension)referenceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider41);
		bindingExtension21.Source = source21;
		bindingExtension21.Path = "ImageSize";
		XamlServiceProvider xamlServiceProvider42 = new XamlServiceProvider();
		Type? typeFromHandle42 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver21 = new XmlNamespaceResolver();
		xmlNamespaceResolver21.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver21.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider42.Add(typeFromHandle42, new XamlTypeResolver(xmlNamespaceResolver21, typeof(IconTextButton).Assembly));
		BindingBase binding21 = ((IMarkupExtension<BindingBase>)bindingExtension21).ProvideValue((IServiceProvider)xamlServiceProvider42);
		image2.SetBinding(VisualElement.WidthRequestProperty, binding21);
		referenceExtension22.Name = "root";
		XamlServiceProvider xamlServiceProvider43 = new XamlServiceProvider();
		Type? typeFromHandle43 = typeof(IProvideValueTarget);
		object[] array22 = new object[0 + 6];
		array22[0] = bindingExtension22;
		array22[1] = image2;
		array22[2] = horizontalStackLayout;
		array22[3] = grid;
		array22[4] = border;
		array22[5] = iconTextButton;
		object service22;
		xamlServiceProvider43.Add(typeFromHandle43, service22 = new SimpleValueTargetProvider(array22, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider43.Add(typeof(IReferenceProvider), service22);
		xamlServiceProvider43.Add(typeof(IRootObjectProvider), service22);
		object source22 = ((IMarkupExtension)referenceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider43);
		bindingExtension22.Source = source22;
		bindingExtension22.Path = "ImageSize";
		XamlServiceProvider xamlServiceProvider44 = new XamlServiceProvider();
		Type? typeFromHandle44 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver22 = new XmlNamespaceResolver();
		xmlNamespaceResolver22.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver22.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider44.Add(typeFromHandle44, new XamlTypeResolver(xmlNamespaceResolver22, typeof(IconTextButton).Assembly));
		BindingBase binding22 = ((IMarkupExtension<BindingBase>)bindingExtension22).ProvideValue((IServiceProvider)xamlServiceProvider44);
		image2.SetBinding(VisualElement.HeightRequestProperty, binding22);
		image2.SetValue(Microsoft.Maui.Controls.Image.AspectProperty, Aspect.AspectFit);
		image2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		horizontalStackLayout.Children.Add(image2);
		referenceExtension23.Name = "root";
		XamlServiceProvider xamlServiceProvider45 = new XamlServiceProvider();
		Type? typeFromHandle45 = typeof(IProvideValueTarget);
		object[] array23 = new object[0 + 6];
		array23[0] = bindingExtension23;
		array23[1] = label2;
		array23[2] = horizontalStackLayout;
		array23[3] = grid;
		array23[4] = border;
		array23[5] = iconTextButton;
		object service23;
		xamlServiceProvider45.Add(typeFromHandle45, service23 = new SimpleValueTargetProvider(array23, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider45.Add(typeof(IReferenceProvider), service23);
		xamlServiceProvider45.Add(typeof(IRootObjectProvider), service23);
		object source23 = ((IMarkupExtension)referenceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider45);
		bindingExtension23.Source = source23;
		bindingExtension23.Path = "Text";
		XamlServiceProvider xamlServiceProvider46 = new XamlServiceProvider();
		Type? typeFromHandle46 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver23 = new XmlNamespaceResolver();
		xmlNamespaceResolver23.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver23.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider46.Add(typeFromHandle46, new XamlTypeResolver(xmlNamespaceResolver23, typeof(IconTextButton).Assembly));
		BindingBase binding23 = ((IMarkupExtension<BindingBase>)bindingExtension23).ProvideValue((IServiceProvider)xamlServiceProvider46);
		label2.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, binding23);
		referenceExtension24.Name = "root";
		XamlServiceProvider xamlServiceProvider47 = new XamlServiceProvider();
		Type? typeFromHandle47 = typeof(IProvideValueTarget);
		object[] array24 = new object[0 + 6];
		array24[0] = bindingExtension24;
		array24[1] = label2;
		array24[2] = horizontalStackLayout;
		array24[3] = grid;
		array24[4] = border;
		array24[5] = iconTextButton;
		object service24;
		xamlServiceProvider47.Add(typeFromHandle47, service24 = new SimpleValueTargetProvider(array24, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider47.Add(typeof(IReferenceProvider), service24);
		xamlServiceProvider47.Add(typeof(IRootObjectProvider), service24);
		object source24 = ((IMarkupExtension)referenceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider47);
		bindingExtension24.Source = source24;
		bindingExtension24.Path = "TextColor";
		XamlServiceProvider xamlServiceProvider48 = new XamlServiceProvider();
		Type? typeFromHandle48 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver24 = new XmlNamespaceResolver();
		xmlNamespaceResolver24.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver24.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider48.Add(typeFromHandle48, new XamlTypeResolver(xmlNamespaceResolver24, typeof(IconTextButton).Assembly));
		BindingBase binding24 = ((IMarkupExtension<BindingBase>)bindingExtension24).ProvideValue((IServiceProvider)xamlServiceProvider48);
		label2.SetBinding(Microsoft.Maui.Controls.Label.TextColorProperty, binding24);
		referenceExtension25.Name = "root";
		XamlServiceProvider xamlServiceProvider49 = new XamlServiceProvider();
		Type? typeFromHandle49 = typeof(IProvideValueTarget);
		object[] array25 = new object[0 + 6];
		array25[0] = bindingExtension25;
		array25[1] = label2;
		array25[2] = horizontalStackLayout;
		array25[3] = grid;
		array25[4] = border;
		array25[5] = iconTextButton;
		object service25;
		xamlServiceProvider49.Add(typeFromHandle49, service25 = new SimpleValueTargetProvider(array25, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider49.Add(typeof(IReferenceProvider), service25);
		xamlServiceProvider49.Add(typeof(IRootObjectProvider), service25);
		object source25 = ((IMarkupExtension)referenceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider49);
		bindingExtension25.Source = source25;
		bindingExtension25.Path = "FontSize";
		XamlServiceProvider xamlServiceProvider50 = new XamlServiceProvider();
		Type? typeFromHandle50 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver25 = new XmlNamespaceResolver();
		xmlNamespaceResolver25.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver25.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider50.Add(typeFromHandle50, new XamlTypeResolver(xmlNamespaceResolver25, typeof(IconTextButton).Assembly));
		BindingBase binding25 = ((IMarkupExtension<BindingBase>)bindingExtension25).ProvideValue((IServiceProvider)xamlServiceProvider50);
		label2.SetBinding(Microsoft.Maui.Controls.Label.FontSizeProperty, binding25);
		referenceExtension26.Name = "root";
		XamlServiceProvider xamlServiceProvider51 = new XamlServiceProvider();
		Type? typeFromHandle51 = typeof(IProvideValueTarget);
		object[] array26 = new object[0 + 6];
		array26[0] = bindingExtension26;
		array26[1] = label2;
		array26[2] = horizontalStackLayout;
		array26[3] = grid;
		array26[4] = border;
		array26[5] = iconTextButton;
		object service26;
		xamlServiceProvider51.Add(typeFromHandle51, service26 = new SimpleValueTargetProvider(array26, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider51.Add(typeof(IReferenceProvider), service26);
		xamlServiceProvider51.Add(typeof(IRootObjectProvider), service26);
		object source26 = ((IMarkupExtension)referenceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider51);
		bindingExtension26.Source = source26;
		bindingExtension26.Path = "FontFamily";
		XamlServiceProvider xamlServiceProvider52 = new XamlServiceProvider();
		Type? typeFromHandle52 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver26 = new XmlNamespaceResolver();
		xmlNamespaceResolver26.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver26.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider52.Add(typeFromHandle52, new XamlTypeResolver(xmlNamespaceResolver26, typeof(IconTextButton).Assembly));
		BindingBase binding26 = ((IMarkupExtension<BindingBase>)bindingExtension26).ProvideValue((IServiceProvider)xamlServiceProvider52);
		label2.SetBinding(Microsoft.Maui.Controls.Label.FontFamilyProperty, binding26);
		referenceExtension27.Name = "root";
		XamlServiceProvider xamlServiceProvider53 = new XamlServiceProvider();
		Type? typeFromHandle53 = typeof(IProvideValueTarget);
		object[] array27 = new object[0 + 6];
		array27[0] = bindingExtension27;
		array27[1] = label2;
		array27[2] = horizontalStackLayout;
		array27[3] = grid;
		array27[4] = border;
		array27[5] = iconTextButton;
		object service27;
		xamlServiceProvider53.Add(typeFromHandle53, service27 = new SimpleValueTargetProvider(array27, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider53.Add(typeof(IReferenceProvider), service27);
		xamlServiceProvider53.Add(typeof(IRootObjectProvider), service27);
		object source27 = ((IMarkupExtension)referenceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider53);
		bindingExtension27.Source = source27;
		bindingExtension27.Path = "FontAttributes";
		XamlServiceProvider xamlServiceProvider54 = new XamlServiceProvider();
		Type? typeFromHandle54 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver27 = new XmlNamespaceResolver();
		xmlNamespaceResolver27.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver27.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider54.Add(typeFromHandle54, new XamlTypeResolver(xmlNamespaceResolver27, typeof(IconTextButton).Assembly));
		BindingBase binding27 = ((IMarkupExtension<BindingBase>)bindingExtension27).ProvideValue((IServiceProvider)xamlServiceProvider54);
		label2.SetBinding(Microsoft.Maui.Controls.Label.FontAttributesProperty, binding27);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		horizontalStackLayout.Children.Add(label2);
		grid.Children.Add(horizontalStackLayout);
		horizontalStackLayout2.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("False"));
		referenceExtension28.Name = "root";
		XamlServiceProvider xamlServiceProvider55 = new XamlServiceProvider();
		Type? typeFromHandle55 = typeof(IProvideValueTarget);
		object[] array28 = new object[0 + 5];
		array28[0] = bindingExtension28;
		array28[1] = horizontalStackLayout2;
		array28[2] = grid;
		array28[3] = border;
		array28[4] = iconTextButton;
		object service28;
		xamlServiceProvider55.Add(typeFromHandle55, service28 = new SimpleValueTargetProvider(array28, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[6] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider55.Add(typeof(IReferenceProvider), service28);
		xamlServiceProvider55.Add(typeof(IRootObjectProvider), service28);
		object source28 = ((IMarkupExtension)referenceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider55);
		bindingExtension28.Source = source28;
		bindingExtension28.Path = "Spacing";
		XamlServiceProvider xamlServiceProvider56 = new XamlServiceProvider();
		Type? typeFromHandle56 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver28 = new XmlNamespaceResolver();
		xmlNamespaceResolver28.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver28.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider56.Add(typeFromHandle56, new XamlTypeResolver(xmlNamespaceResolver28, typeof(IconTextButton).Assembly));
		BindingBase binding28 = ((IMarkupExtension<BindingBase>)bindingExtension28).ProvideValue((IServiceProvider)xamlServiceProvider56);
		horizontalStackLayout2.SetBinding(StackBase.SpacingProperty, binding28);
		horizontalStackLayout2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		horizontalStackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		referenceExtension29.Name = "root";
		XamlServiceProvider xamlServiceProvider57 = new XamlServiceProvider();
		Type? typeFromHandle57 = typeof(IProvideValueTarget);
		object[] array29 = new object[0 + 6];
		array29[0] = bindingExtension29;
		array29[1] = label3;
		array29[2] = horizontalStackLayout2;
		array29[3] = grid;
		array29[4] = border;
		array29[5] = iconTextButton;
		object service29;
		xamlServiceProvider57.Add(typeFromHandle57, service29 = new SimpleValueTargetProvider(array29, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider57.Add(typeof(IReferenceProvider), service29);
		xamlServiceProvider57.Add(typeof(IRootObjectProvider), service29);
		object source29 = ((IMarkupExtension)referenceExtension29).ProvideValue((IServiceProvider)xamlServiceProvider57);
		bindingExtension29.Source = source29;
		bindingExtension29.Path = "Text";
		XamlServiceProvider xamlServiceProvider58 = new XamlServiceProvider();
		Type? typeFromHandle58 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver29 = new XmlNamespaceResolver();
		xmlNamespaceResolver29.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver29.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider58.Add(typeFromHandle58, new XamlTypeResolver(xmlNamespaceResolver29, typeof(IconTextButton).Assembly));
		BindingBase binding29 = ((IMarkupExtension<BindingBase>)bindingExtension29).ProvideValue((IServiceProvider)xamlServiceProvider58);
		label3.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, binding29);
		referenceExtension30.Name = "root";
		XamlServiceProvider xamlServiceProvider59 = new XamlServiceProvider();
		Type? typeFromHandle59 = typeof(IProvideValueTarget);
		object[] array30 = new object[0 + 6];
		array30[0] = bindingExtension30;
		array30[1] = label3;
		array30[2] = horizontalStackLayout2;
		array30[3] = grid;
		array30[4] = border;
		array30[5] = iconTextButton;
		object service30;
		xamlServiceProvider59.Add(typeFromHandle59, service30 = new SimpleValueTargetProvider(array30, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider59.Add(typeof(IReferenceProvider), service30);
		xamlServiceProvider59.Add(typeof(IRootObjectProvider), service30);
		object source30 = ((IMarkupExtension)referenceExtension30).ProvideValue((IServiceProvider)xamlServiceProvider59);
		bindingExtension30.Source = source30;
		bindingExtension30.Path = "TextColor";
		XamlServiceProvider xamlServiceProvider60 = new XamlServiceProvider();
		Type? typeFromHandle60 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver30 = new XmlNamespaceResolver();
		xmlNamespaceResolver30.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver30.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider60.Add(typeFromHandle60, new XamlTypeResolver(xmlNamespaceResolver30, typeof(IconTextButton).Assembly));
		BindingBase binding30 = ((IMarkupExtension<BindingBase>)bindingExtension30).ProvideValue((IServiceProvider)xamlServiceProvider60);
		label3.SetBinding(Microsoft.Maui.Controls.Label.TextColorProperty, binding30);
		referenceExtension31.Name = "root";
		XamlServiceProvider xamlServiceProvider61 = new XamlServiceProvider();
		Type? typeFromHandle61 = typeof(IProvideValueTarget);
		object[] array31 = new object[0 + 6];
		array31[0] = bindingExtension31;
		array31[1] = label3;
		array31[2] = horizontalStackLayout2;
		array31[3] = grid;
		array31[4] = border;
		array31[5] = iconTextButton;
		object service31;
		xamlServiceProvider61.Add(typeFromHandle61, service31 = new SimpleValueTargetProvider(array31, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider61.Add(typeof(IReferenceProvider), service31);
		xamlServiceProvider61.Add(typeof(IRootObjectProvider), service31);
		object source31 = ((IMarkupExtension)referenceExtension31).ProvideValue((IServiceProvider)xamlServiceProvider61);
		bindingExtension31.Source = source31;
		bindingExtension31.Path = "FontSize";
		XamlServiceProvider xamlServiceProvider62 = new XamlServiceProvider();
		Type? typeFromHandle62 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver31 = new XmlNamespaceResolver();
		xmlNamespaceResolver31.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver31.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider62.Add(typeFromHandle62, new XamlTypeResolver(xmlNamespaceResolver31, typeof(IconTextButton).Assembly));
		BindingBase binding31 = ((IMarkupExtension<BindingBase>)bindingExtension31).ProvideValue((IServiceProvider)xamlServiceProvider62);
		label3.SetBinding(Microsoft.Maui.Controls.Label.FontSizeProperty, binding31);
		referenceExtension32.Name = "root";
		XamlServiceProvider xamlServiceProvider63 = new XamlServiceProvider();
		Type? typeFromHandle63 = typeof(IProvideValueTarget);
		object[] array32 = new object[0 + 6];
		array32[0] = bindingExtension32;
		array32[1] = label3;
		array32[2] = horizontalStackLayout2;
		array32[3] = grid;
		array32[4] = border;
		array32[5] = iconTextButton;
		object service32;
		xamlServiceProvider63.Add(typeFromHandle63, service32 = new SimpleValueTargetProvider(array32, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider63.Add(typeof(IReferenceProvider), service32);
		xamlServiceProvider63.Add(typeof(IRootObjectProvider), service32);
		object source32 = ((IMarkupExtension)referenceExtension32).ProvideValue((IServiceProvider)xamlServiceProvider63);
		bindingExtension32.Source = source32;
		bindingExtension32.Path = "FontFamily";
		XamlServiceProvider xamlServiceProvider64 = new XamlServiceProvider();
		Type? typeFromHandle64 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver32 = new XmlNamespaceResolver();
		xmlNamespaceResolver32.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver32.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider64.Add(typeFromHandle64, new XamlTypeResolver(xmlNamespaceResolver32, typeof(IconTextButton).Assembly));
		BindingBase binding32 = ((IMarkupExtension<BindingBase>)bindingExtension32).ProvideValue((IServiceProvider)xamlServiceProvider64);
		label3.SetBinding(Microsoft.Maui.Controls.Label.FontFamilyProperty, binding32);
		referenceExtension33.Name = "root";
		XamlServiceProvider xamlServiceProvider65 = new XamlServiceProvider();
		Type? typeFromHandle65 = typeof(IProvideValueTarget);
		object[] array33 = new object[0 + 6];
		array33[0] = bindingExtension33;
		array33[1] = label3;
		array33[2] = horizontalStackLayout2;
		array33[3] = grid;
		array33[4] = border;
		array33[5] = iconTextButton;
		object service33;
		xamlServiceProvider65.Add(typeFromHandle65, service33 = new SimpleValueTargetProvider(array33, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider65.Add(typeof(IReferenceProvider), service33);
		xamlServiceProvider65.Add(typeof(IRootObjectProvider), service33);
		object source33 = ((IMarkupExtension)referenceExtension33).ProvideValue((IServiceProvider)xamlServiceProvider65);
		bindingExtension33.Source = source33;
		bindingExtension33.Path = "FontAttributes";
		XamlServiceProvider xamlServiceProvider66 = new XamlServiceProvider();
		Type? typeFromHandle66 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver33 = new XmlNamespaceResolver();
		xmlNamespaceResolver33.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver33.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider66.Add(typeFromHandle66, new XamlTypeResolver(xmlNamespaceResolver33, typeof(IconTextButton).Assembly));
		BindingBase binding33 = ((IMarkupExtension<BindingBase>)bindingExtension33).ProvideValue((IServiceProvider)xamlServiceProvider66);
		label3.SetBinding(Microsoft.Maui.Controls.Label.FontAttributesProperty, binding33);
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label3.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		horizontalStackLayout2.Children.Add(label3);
		referenceExtension34.Name = "root";
		XamlServiceProvider xamlServiceProvider67 = new XamlServiceProvider();
		Type? typeFromHandle67 = typeof(IProvideValueTarget);
		object[] array34 = new object[0 + 6];
		array34[0] = bindingExtension34;
		array34[1] = image3;
		array34[2] = horizontalStackLayout2;
		array34[3] = grid;
		array34[4] = border;
		array34[5] = iconTextButton;
		object service34;
		xamlServiceProvider67.Add(typeFromHandle67, service34 = new SimpleValueTargetProvider(array34, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider67.Add(typeof(IReferenceProvider), service34);
		xamlServiceProvider67.Add(typeof(IRootObjectProvider), service34);
		object source34 = ((IMarkupExtension)referenceExtension34).ProvideValue((IServiceProvider)xamlServiceProvider67);
		bindingExtension34.Source = source34;
		bindingExtension34.Path = "ImageSource";
		XamlServiceProvider xamlServiceProvider68 = new XamlServiceProvider();
		Type? typeFromHandle68 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver34 = new XmlNamespaceResolver();
		xmlNamespaceResolver34.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver34.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider68.Add(typeFromHandle68, new XamlTypeResolver(xmlNamespaceResolver34, typeof(IconTextButton).Assembly));
		BindingBase binding34 = ((IMarkupExtension<BindingBase>)bindingExtension34).ProvideValue((IServiceProvider)xamlServiceProvider68);
		image3.SetBinding(Microsoft.Maui.Controls.Image.SourceProperty, binding34);
		referenceExtension35.Name = "root";
		XamlServiceProvider xamlServiceProvider69 = new XamlServiceProvider();
		Type? typeFromHandle69 = typeof(IProvideValueTarget);
		object[] array35 = new object[0 + 6];
		array35[0] = bindingExtension35;
		array35[1] = image3;
		array35[2] = horizontalStackLayout2;
		array35[3] = grid;
		array35[4] = border;
		array35[5] = iconTextButton;
		object service35;
		xamlServiceProvider69.Add(typeFromHandle69, service35 = new SimpleValueTargetProvider(array35, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider69.Add(typeof(IReferenceProvider), service35);
		xamlServiceProvider69.Add(typeof(IRootObjectProvider), service35);
		object source35 = ((IMarkupExtension)referenceExtension35).ProvideValue((IServiceProvider)xamlServiceProvider69);
		bindingExtension35.Source = source35;
		bindingExtension35.Path = "ImageSize";
		XamlServiceProvider xamlServiceProvider70 = new XamlServiceProvider();
		Type? typeFromHandle70 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver35 = new XmlNamespaceResolver();
		xmlNamespaceResolver35.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver35.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider70.Add(typeFromHandle70, new XamlTypeResolver(xmlNamespaceResolver35, typeof(IconTextButton).Assembly));
		BindingBase binding35 = ((IMarkupExtension<BindingBase>)bindingExtension35).ProvideValue((IServiceProvider)xamlServiceProvider70);
		image3.SetBinding(VisualElement.WidthRequestProperty, binding35);
		referenceExtension36.Name = "root";
		XamlServiceProvider xamlServiceProvider71 = new XamlServiceProvider();
		Type? typeFromHandle71 = typeof(IProvideValueTarget);
		object[] array36 = new object[0 + 6];
		array36[0] = bindingExtension36;
		array36[1] = image3;
		array36[2] = horizontalStackLayout2;
		array36[3] = grid;
		array36[4] = border;
		array36[5] = iconTextButton;
		object service36;
		xamlServiceProvider71.Add(typeFromHandle71, service36 = new SimpleValueTargetProvider(array36, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[7] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, iconTextButton));
		xamlServiceProvider71.Add(typeof(IReferenceProvider), service36);
		xamlServiceProvider71.Add(typeof(IRootObjectProvider), service36);
		object source36 = ((IMarkupExtension)referenceExtension36).ProvideValue((IServiceProvider)xamlServiceProvider71);
		bindingExtension36.Source = source36;
		bindingExtension36.Path = "ImageSize";
		XamlServiceProvider xamlServiceProvider72 = new XamlServiceProvider();
		Type? typeFromHandle72 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver36 = new XmlNamespaceResolver();
		xmlNamespaceResolver36.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver36.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xamlServiceProvider72.Add(typeFromHandle72, new XamlTypeResolver(xmlNamespaceResolver36, typeof(IconTextButton).Assembly));
		BindingBase binding36 = ((IMarkupExtension<BindingBase>)bindingExtension36).ProvideValue((IServiceProvider)xamlServiceProvider72);
		image3.SetBinding(VisualElement.HeightRequestProperty, binding36);
		image3.SetValue(Microsoft.Maui.Controls.Image.AspectProperty, Aspect.AspectFit);
		image3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		horizontalStackLayout2.Children.Add(image3);
		grid.Children.Add(horizontalStackLayout2);
		border.SetValue(Border.ContentProperty, grid);
		iconTextButton.SetValue(ContentView.ContentProperty, border);
	}
}
