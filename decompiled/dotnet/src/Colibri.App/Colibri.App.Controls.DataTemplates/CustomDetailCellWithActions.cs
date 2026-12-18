using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Controls.Converters;
using Colibri.App.Helpers;
using Colibri.App.Models.Controls;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls.DataTemplates;

[XamlFilePath("Controls/DataTemplates/CustomDetailCellWithActions.xaml")]
public class CustomDetailCellWithActions : ContentView
{
	public static readonly BindableProperty DataSourceProperty = BindableProperty.Create("DataSource", typeof(ActionItem), typeof(CustomDetailCellWithActions), null, BindingMode.TwoWay);

	public static readonly BindableProperty ImageLeftProperty = BindableProperty.Create("ImageLeft", typeof(string), typeof(CustomDetailCellWithActions), string.Empty, BindingMode.OneWay, null, ImageLeftPropertyChanged);

	public static readonly BindableProperty TextProperty = BindableProperty.Create("Text", typeof(string), typeof(CustomDetailCellWithActions), string.Empty, BindingMode.OneWay, null, TextPropertyChanged);

	public static readonly BindableProperty DetailProperty = BindableProperty.Create("Detail", typeof(string), typeof(CustomDetailCellWithActions), string.Empty, BindingMode.OneWay, null, DetailPropertyChanged);

	public static readonly BindableProperty ImageRightProperty = BindableProperty.Create("ImageRight", typeof(string), typeof(CustomDetailCellWithActions), string.Empty, BindingMode.OneWay, null, ImageRightPropertyChanged);

	public static readonly BindableProperty TitleFontAttributesProperty = BindableProperty.Create("TitleFontAttributes", typeof(FontAttributes), typeof(CustomDetailCellWithActions), FontAttributes.Bold, BindingMode.OneWay, null, TextPropertyChanged);

	public static readonly BindableProperty TitleTextColorProperty = BindableProperty.Create("TitleTextColor", typeof(string), typeof(CustomDetailCellWithActions));

	public static readonly BindableProperty TitleFontSizeProperty = BindableProperty.Create("TitleFontSize", typeof(double), typeof(CustomDetailCellWithActions), 16.0, BindingMode.OneWay, null, TextPropertyChanged);

	public static readonly BindableProperty DetailFontAttributesProperty = BindableProperty.Create("DetailFontAttributes", typeof(FontAttributes), typeof(CustomDetailCellWithActions), FontAttributes.None, BindingMode.OneWay, null, DetailPropertyChanged);

	public static readonly BindableProperty DetailTextColorProperty = BindableProperty.Create("DetailTextColor", typeof(string), typeof(CustomDetailCellWithActions));

	public static readonly BindableProperty DetailFontSizeProperty = BindableProperty.Create("DetailFontSize", typeof(double), typeof(CustomDetailCellWithActions), 12.0, BindingMode.OneWay, null, DetailPropertyChanged);

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Image CImageLeft;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label CTitle;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label CDetail;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Image CImageRight;

	public ActionItem DataSource
	{
		get
		{
			return (ActionItem)GetValue(DataSourceProperty);
		}
		set
		{
			SetValue(DataSourceProperty, value);
			OnPropertyChanged("DataSource");
		}
	}

	public string ImageLeft
	{
		get
		{
			return (string)GetValue(ImageLeftProperty);
		}
		set
		{
			SetValue(ImageLeftProperty, value);
			OnPropertyChanged("ImageLeft");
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
			OnPropertyChanged("Text");
		}
	}

	public string Detail
	{
		get
		{
			return (string)GetValue(DetailProperty);
		}
		set
		{
			SetValue(DetailProperty, value);
			OnPropertyChanged("Detail");
		}
	}

	public string ImageRight
	{
		get
		{
			return (string)GetValue(ImageRightProperty);
		}
		set
		{
			SetValue(ImageRightProperty, value);
			OnPropertyChanged("ImageRight");
		}
	}

	public FontAttributes TitleFontAttributes
	{
		get
		{
			return (FontAttributes)GetValue(TitleFontAttributesProperty);
		}
		set
		{
			SetValue(TitleFontAttributesProperty, value);
			OnPropertyChanged("TitleFontAttributes");
		}
	}

	public string TitleTextColor
	{
		get
		{
			return (string)GetValue(TitleTextColorProperty);
		}
		set
		{
			SetValue(TitleTextColorProperty, value);
			OnPropertyChanged("TitleTextColor");
		}
	}

	public double TitleFontSize
	{
		get
		{
			return (double)GetValue(TitleFontSizeProperty);
		}
		set
		{
			SetValue(TitleFontSizeProperty, value);
			OnPropertyChanged("TitleFontSize");
		}
	}

	public FontAttributes DetailFontAttributes
	{
		get
		{
			return (FontAttributes)GetValue(DetailFontAttributesProperty);
		}
		set
		{
			SetValue(DetailFontAttributesProperty, value);
			OnPropertyChanged("DetailFontAttributes");
		}
	}

	public string DetailTextColor
	{
		get
		{
			return (string)GetValue(DetailTextColorProperty);
		}
		set
		{
			SetValue(DetailTextColorProperty, value);
			OnPropertyChanged("DetailTextColor");
		}
	}

	public double DetailFontSize
	{
		get
		{
			return (double)GetValue(DetailFontSizeProperty);
		}
		set
		{
			SetValue(DetailFontSizeProperty, value);
			OnPropertyChanged("DetailFontSize");
		}
	}

	public CustomDetailCellWithActions()
	{
		InitializeComponent();
		RegisterThemeFlag();
	}

	private static void ImageLeftPropertyChanged(BindableObject bindable, object oldValue, object newValue)
	{
		CustomDetailCellWithActions customDetailCellWithActions = (CustomDetailCellWithActions)bindable;
		if (string.IsNullOrEmpty((string)newValue))
		{
			customDetailCellWithActions.CImageLeft.IsVisible = false;
		}
		Microsoft.Maui.Controls.Image cImageLeft = customDetailCellWithActions.CImageLeft;
		ImageSource source = (customDetailCellWithActions.CImageLeft.Source = GetFontImageSource((string)newValue));
		cImageLeft.Source = source;
	}

	private static void TextPropertyChanged(BindableObject bindable, object oldValue, object newValue)
	{
		try
		{
			CustomDetailCellWithActions customDetailCellWithActions = (CustomDetailCellWithActions)bindable;
			ResourceDictionary currentDictionary = ThemeManager.GetCurrentDictionary();
			customDetailCellWithActions.CTitle.Text = (string)newValue;
			customDetailCellWithActions.CTitle.FontAttributes = customDetailCellWithActions.TitleFontAttributes;
			customDetailCellWithActions.CTitle.TextColor = (Color)currentDictionary[customDetailCellWithActions.TitleTextColor];
			customDetailCellWithActions.CTitle.FontSize = customDetailCellWithActions.TitleFontSize;
		}
		catch (Exception exception)
		{
			ILogService service = ServiceLocator.GetService<ILogService>();
			service.LogError("TextPropertyChanged", exception);
		}
	}

	private static void DetailPropertyChanged(BindableObject bindable, object oldValue, object newValue)
	{
		try
		{
			CustomDetailCellWithActions customDetailCellWithActions = (CustomDetailCellWithActions)bindable;
			ResourceDictionary currentDictionary = ThemeManager.GetCurrentDictionary();
			customDetailCellWithActions.CDetail.Text = (string)newValue;
			customDetailCellWithActions.CDetail.FontAttributes = customDetailCellWithActions.DetailFontAttributes;
			customDetailCellWithActions.CDetail.TextColor = (Color)currentDictionary[customDetailCellWithActions.DetailTextColor];
			customDetailCellWithActions.CDetail.FontSize = customDetailCellWithActions.DetailFontSize;
		}
		catch (Exception exception)
		{
			ILogService service = ServiceLocator.GetService<ILogService>();
			service.LogError("TextPropertyChanged", exception);
		}
	}

	private static void ImageRightPropertyChanged(BindableObject bindable, object oldValue, object newValue)
	{
		CustomDetailCellWithActions customDetailCellWithActions = (CustomDetailCellWithActions)bindable;
		if (string.IsNullOrEmpty((string)newValue))
		{
			customDetailCellWithActions.CImageRight.IsVisible = false;
		}
		customDetailCellWithActions.CImageRight.Source = GetFontImageSource((string)newValue);
	}

	private static FontImageSource GetFontImageSource(string nameFontIcon, string nameFontFamily = "FASolid")
	{
		ResourceDictionary currentDictionary = ThemeManager.GetCurrentDictionary();
		Color color = (Color)currentDictionary["TxtContrast"];
		return new FontImageSource
		{
			Glyph = (string)new StringToFontAwesomeIconConverter().Convert(nameFontIcon, null, null, null),
			FontFamily = nameFontFamily,
			Size = 26.0,
			Color = color
		};
	}

	private void RegisterThemeFlag()
	{
		WeakReferenceMessenger.Default.Register(this, (object recipient, ThemeFlag message) =>
		{
			ResourceDictionary currentDictionary = ThemeManager.GetCurrentDictionary();
			CTitle.TextColor = (Color)currentDictionary[TitleTextColor];
			CDetail.TextColor = (Color)currentDictionary[DetailTextColor];
		});
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("CImageLeft")]
	[MemberNotNull("CTitle")]
	[MemberNotNull("CDetail")]
	[MemberNotNull("CImageRight")]
	private void InitializeComponent()
	{
		StringToBxlIconConverter value = new StringToBxlIconConverter();
		Microsoft.Maui.Controls.Image image = new Microsoft.Maui.Controls.Image();
		Microsoft.Maui.Controls.Label label = new Microsoft.Maui.Controls.Label();
		Microsoft.Maui.Controls.Label label2 = new Microsoft.Maui.Controls.Label();
		Microsoft.Maui.Controls.Image image2 = new Microsoft.Maui.Controls.Image();
		Grid grid = new Grid();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		CustomDetailCellWithActions customDetailCellWithActions;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(customDetailCellWithActions = this) ?? new NameScope());
		NameScope.SetNameScope(customDetailCellWithActions, nameScope);
		verticalStackLayout.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		image.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CImageLeft", (object)image);
		if (image.StyleId == null)
		{
			image.StyleId = "CImageLeft";
		}
		label.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CTitle", (object)label);
		if (label.StyleId == null)
		{
			label.StyleId = "CTitle";
		}
		label2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CDetail", (object)label2);
		if (label2.StyleId == null)
		{
			label2.StyleId = "CDetail";
		}
		image2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CImageRight", (object)image2);
		if (image2.StyleId == null)
		{
			image2.StyleId = "CImageRight";
		}
		CImageLeft = image;
		CTitle = label;
		CDetail = label2;
		CImageRight = image2;
		customDetailCellWithActions.Resources.Add("stringToBxlIconConverter", value);
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 20.0));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		image.SetValue(Grid.RowSpanProperty, 2);
		image.SetValue(Grid.ColumnProperty, 0);
		image.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		image.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		image.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		grid.Children.Add(image);
		label.SetValue(Grid.RowProperty, 0);
		label.SetValue(Grid.ColumnProperty, 1);
		label.SetValue(Microsoft.Maui.Controls.Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label.SetValue(View.MarginProperty, new Thickness(0.0));
		label.SetValue(Microsoft.Maui.Controls.Label.PaddingProperty, new Thickness(0.0));
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid.Children.Add(label);
		label2.SetValue(Grid.RowProperty, 1);
		label2.SetValue(Grid.ColumnProperty, 1);
		label2.SetValue(Microsoft.Maui.Controls.Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Microsoft.Maui.Controls.Label.PaddingProperty, new Thickness(0.0));
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.CenterAndExpand);
		grid.Children.Add(label2);
		image2.SetValue(Grid.RowSpanProperty, 2);
		image2.SetValue(Grid.ColumnProperty, 2);
		image2.SetValue(View.VerticalOptionsProperty, LayoutOptions.CenterAndExpand);
		image2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		image2.SetValue(View.MarginProperty, new Thickness(0.0, 5.0));
		grid.Children.Add(image2);
		verticalStackLayout.Children.Add(grid);
		customDetailCellWithActions.SetValue(ContentView.ContentProperty, verticalStackLayout);
	}
}
