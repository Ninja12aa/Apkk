using System;
using System.CodeDom.Compiler;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using Colibri.App.Controls.Converters;
using Colibri.App.Models.Transfer;
using Colibri.App.Models.UIModels;
using Colibri.App.ViewModels.Home.Transfer;
using CommunityToolkit.Maui.Converters;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Home.Transfer;

[XamlFilePath("Features/Home/Transfer/Voucher.xaml")]
public class Voucher : BasePage
{
	private VoucherViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Grid shareContent;

	public Voucher(VoucherViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		HideNavBar();
		BindingContext = vm;
		_vm = vm;
	}

	public void LoadInitialData(Transaction transaction, bool success, string message = "")
	{
		_vm.LoadInitialData(transaction, success, message);
	}

	protected override bool OnBackButtonPressed()
	{
		return true;
	}

	private async void ShareButton_Clicked(object sender, EventArgs e)
	{
		await _vm.ShareVoucherAsync(shareContent);
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("shareContent")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		StringToFontAwesomeIconConverter value = new StringToFontAwesomeIconConverter();
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		Image image = new Image();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		FontImageSource fontImageSource = new FontImageSource();
		Image image2 = new Image();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Label label = new Label();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		Span span = new Span();
		Span span2 = new Span();
		BindingExtension bindingExtension7 = new BindingExtension();
		Span span3 = new Span();
		FormattedString formattedString = new FormattedString();
		Label label2 = new Label();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		DataTemplate dataTemplate = new DataTemplate();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label3 = new Label();
		StackLayout stackLayout = new StackLayout();
		StackLayout stackLayout2 = new StackLayout();
		Border border = new Border();
		StackLayout stackLayout3 = new StackLayout();
		BindingExtension bindingExtension12 = new BindingExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		BindingExtension bindingExtension14 = new BindingExtension();
		Button button2 = new Button();
		StackLayout stackLayout4 = new StackLayout();
		Grid grid = new Grid();
		Border border2 = new Border();
		Grid grid2 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid3 = new Grid();
		Voucher voucher;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(voucher = this) ?? new NameScope());
		NameScope.SetNameScope(voucher, nameScope);
		grid3.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("shareContent", (object)grid2);
		if (grid2.StyleId == null)
		{
			grid2.StyleId = "shareContent";
		}
		image.transientNamescope = nameScope;
		border2.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		stackLayout3.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		image2.transientNamescope = nameScope;
		fontImageSource.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		span3.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		stackLayout2.transientNamescope = nameScope;
		verticalStackLayout2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		stackLayout4.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		shareContent = grid2;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)voucher).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		voucher.Resources.Add("stringToFontAwesomeIconConverter", value);
		ICommunityToolkitValueConverter value2 = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		voucher.Resources.Add("InvertedBoolConverter", value2);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0));
		grid2.SetValue(Grid.RowProperty, 1);
		grid2.SetValue(View.MarginProperty, new Thickness(0.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		grid2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(20.0));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid2).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		image.SetValue(Grid.RowProperty, 0);
		bindingExtension.Path = "ImageLogo";
		bindingExtension.TypedBinding = new TypedBinding<VoucherViewModel, string>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.ImageLogo, true) : default((string, bool)), (VoucherViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ImageLogo = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "ImageLogo")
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
		image.SetBinding(Image.SourceProperty, typedBinding);
		image.SetValue(View.MarginProperty, new Thickness(0.0, 15.0));
		image.SetValue(VisualElement.HeightRequestProperty, 50.0);
		image.SetValue(View.VerticalOptionsProperty, LayoutOptions.CenterAndExpand);
		image.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		grid2.Children.Add(image);
		border2.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension3.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(36, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)border2).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource3.Key);
		border2.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension4.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(44, 29)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)stackLayout3).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource4.Key);
		stackLayout3.SetValue(Grid.RowProperty, 0);
		stackLayout3.SetValue(View.MarginProperty, new Thickness(20.0, 40.0));
		stackLayout3.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		verticalStackLayout.SetValue(Grid.ColumnProperty, 1);
		verticalStackLayout.SetValue(StackBase.SpacingProperty, 15.0);
		image2.SetValue(Grid.RowSpanProperty, 2);
		image2.SetValue(Grid.ColumnProperty, 0);
		image2.SetValue(VisualElement.MinimumHeightRequestProperty, 40.0);
		image2.SetValue(View.MarginProperty, new Thickness(0.0, 15.0, 0.0, 0.0));
		image2.SetValue(Element.AutomationIdProperty, "ImgStatus-Voucher");
		fontImageSource.SetValue(FontImageSource.FontFamilyProperty, "FALight");
		staticResourceExtension.Key = "stringToFontAwesomeIconConverter";
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension
		{
			Key = "stringToFontAwesomeIconConverter"
		};
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 11];
		array[0] = bindingExtension2;
		array[1] = fontImageSource;
		array[2] = image2;
		array[3] = verticalStackLayout;
		array[4] = stackLayout3;
		array[5] = grid;
		array[6] = border2;
		array[7] = grid2;
		array[8] = scrollView;
		array[9] = grid3;
		array[10] = voucher;
		object service;
		xamlServiceProvider5.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[12]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope
		}, voucher));
		xamlServiceProvider5.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider5.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(60, 45)));
		object converter = staticResourceExtension3.ProvideValue(xamlServiceProvider5);
		bindingExtension2.Converter = (IValueConverter)converter;
		bindingExtension2.Path = "StatusIcon";
		bindingExtension2.TypedBinding = new TypedBinding<VoucherViewModel, string>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.StatusIcon, true) : default((string, bool)), (VoucherViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.StatusIcon = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "StatusIcon")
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
		fontImageSource.SetBinding(FontImageSource.GlyphProperty, typedBinding2);
		bindingExtension3.Path = "StatusColorIcon";
		bindingExtension3.TypedBinding = new TypedBinding<VoucherViewModel, Color>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.StatusColorIcon, true) : default((Color, bool)), (VoucherViewModel P_0, Color P_1) =>
		{
			if (P_0 != null)
			{
				P_0.StatusColorIcon = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "StatusColorIcon")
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
		fontImageSource.SetBinding(FontImageSource.ColorProperty, typedBinding3);
		fontImageSource.SetValue(FontImageSource.SizeProperty, 36.0);
		image2.SetValue(Image.SourceProperty, fontImageSource);
		verticalStackLayout.Children.Add(image2);
		bindingExtension4.Path = "StatusDescription";
		bindingExtension4.TypedBinding = new TypedBinding<VoucherViewModel, string>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.StatusDescription, true) : default((string, bool)), (VoucherViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.StatusDescription = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "StatusDescription")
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
		label.SetBinding(Label.TextProperty, typedBinding4);
		dynamicResourceExtension5.Key = "Default80";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(68, 37)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label.SetValue(Label.FontSizeProperty, 16.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Element.AutomationIdProperty, "LblStatusDesc-Voucher");
		verticalStackLayout.Children.Add(label);
		bindingExtension5.Path = "Success";
		bindingExtension5.TypedBinding = new TypedBinding<VoucherViewModel, bool>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.Success, true) : default((bool, bool)), (VoucherViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Success = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "Success")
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
		label2.SetBinding(VisualElement.IsVisibleProperty, typedBinding5);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension6.Key = "Default80";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(79, 37)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label2.SetValue(Label.FontSizeProperty, 22.0);
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label2.SetValue(Element.AutomationIdProperty, "LblAmount-Voucher");
		bindingExtension6.Path = "TransferData.AmountFmt";
		bindingExtension6.TypedBinding = new TypedBinding<VoucherViewModel, string>((VoucherViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((TransferBaseViewModel)obj).TransferData;
				if (obj != null)
				{
					return (((Transaction)obj).AmountFmt, true);
				}
			}
			return ((string, bool))default;
		}, (VoucherViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((TransferBaseViewModel)obj).TransferData;
				if (obj != null)
				{
					((Transaction)obj).AmountFmt = P_1;
				}
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[2]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "TransferData"),
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0.TransferData, "AmountFmt")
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
		span.SetBinding(Span.TextProperty, typedBinding6);
		formattedString.Spans.Add(span);
		span2.SetValue(Span.TextProperty, " ");
		formattedString.Spans.Add(span2);
		bindingExtension7.Path = "TransferData.Origin.CurrencyCode";
		bindingExtension7.TypedBinding = new TypedBinding<VoucherViewModel, string>((VoucherViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((TransferBaseViewModel)obj).TransferData;
				if (obj != null)
				{
					obj = ((Transaction)obj).Origin;
					if (obj != null)
					{
						return (((TransferItem)obj).CurrencyCode, true);
					}
				}
			}
			return ((string, bool))default;
		}, (VoucherViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((TransferBaseViewModel)obj).TransferData;
				if (obj != null)
				{
					obj = ((Transaction)obj).Origin;
					if (obj != null)
					{
						((TransferItem)obj).CurrencyCode = P_1;
					}
				}
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[3]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "TransferData"),
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0.TransferData, "Origin"),
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0.TransferData.Origin, "CurrencyCode")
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
		span3.SetBinding(Span.TextProperty, typedBinding7);
		formattedString.Spans.Add(span3);
		label2.SetValue(Label.FormattedTextProperty, formattedString);
		verticalStackLayout.Children.Add(label2);
		stackLayout3.Children.Add(verticalStackLayout);
		border.SetValue(Grid.RowProperty, 1);
		border.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension7.Key = "Primary10";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(99, 37)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)stackLayout2).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource7.Key);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		bindingExtension8.Path = "Success";
		bindingExtension8.TypedBinding = new TypedBinding<VoucherViewModel, bool>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.Success, true) : default((bool, bool)), (VoucherViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Success = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "Success")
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
		verticalStackLayout2.SetBinding(VisualElement.IsVisibleProperty, typedBinding8);
		bindingExtension9.Path = "SuccessDataList";
		bindingExtension9.TypedBinding = new TypedBinding<VoucherViewModel, ObservableCollection<KeyValueItem>>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.SuccessDataList, true) : default((ObservableCollection<KeyValueItem>, bool)), (VoucherViewModel P_0, ObservableCollection<KeyValueItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.SuccessDataList = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "SuccessDataList")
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
		verticalStackLayout2.SetBinding(BindableLayout.ItemsSourceProperty, typedBinding9);
		verticalStackLayout2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0, 10.0));
		NameScope _scope0 = nameScope;
		NameScope _scope1 = nameScope;
		NameScope _scope2 = nameScope;
		NameScope _scope3 = nameScope;
		NameScope _scope4 = nameScope;
		NameScope _scope5 = nameScope;
		NameScope _scope6 = nameScope;
		NameScope _scope7 = nameScope;
		NameScope _scope8 = nameScope;
		NameScope _scope9 = nameScope;
		NameScope _scope10 = nameScope;
		NameScope _scope11 = nameScope;
		NameScope _scope12 = nameScope;
		NameScope _scope13 = nameScope;
		NameScope _scope14 = nameScope;
		NameScope _scope15 = nameScope;
		NameScope _scope16 = nameScope;
		NameScope _scope17 = nameScope;
		NameScope _scope18 = nameScope;
		NameScope _scope19 = nameScope;
		NameScope _scope20 = nameScope;
		NameScope _scope21 = nameScope;
		NameScope _scope22 = nameScope;
		NameScope _scope23 = nameScope;
		NameScope _scope24 = nameScope;
		NameScope _scope25 = nameScope;
		NameScope _scope26 = nameScope;
		NameScope _scope27 = nameScope;
		NameScope _scope28 = nameScope;
		NameScope _scope29 = nameScope;
		NameScope _scope30 = nameScope;
		NameScope _scope31 = nameScope;
		NameScope _scope32 = nameScope;
		NameScope _scope33 = nameScope;
		NameScope _scope34 = nameScope;
		NameScope _scope35 = nameScope;
		NameScope _scope36 = nameScope;
		NameScope _scope37 = nameScope;
		NameScope _scope38 = nameScope;
		NameScope _scope39 = nameScope;
		NameScope _scope40 = nameScope;
		NameScope _scope41 = nameScope;
		NameScope _scope42 = nameScope;
		NameScope _scope43 = nameScope;
		NameScope _scope44 = nameScope;
		NameScope _scope45 = nameScope;
		NameScope _scope46 = nameScope;
		NameScope _scope47 = nameScope;
		NameScope _scope48 = nameScope;
		NameScope _scope49 = nameScope;
		NameScope _scope50 = nameScope;
		NameScope _scope51 = nameScope;
		NameScope _scope52 = nameScope;
		NameScope _scope53 = nameScope;
		NameScope _scope54 = nameScope;
		NameScope _scope55 = nameScope;
		NameScope _scope56 = nameScope;
		NameScope _scope57 = nameScope;
		NameScope _scope58 = nameScope;
		NameScope _scope59 = nameScope;
		NameScope _scope60 = nameScope;
		NameScope _scope61 = nameScope;
		NameScope _scope62 = nameScope;
		NameScope _scope63 = nameScope;
		NameScope _scope64 = nameScope;
		NameScope _scope65 = nameScope;
		NameScope _scope66 = nameScope;
		NameScope _scope67 = nameScope;
		NameScope _scope68 = nameScope;
		NameScope _scope69 = nameScope;
		NameScope _scope70 = nameScope;
		NameScope _scope71 = nameScope;
		NameScope _scope72 = nameScope;
		NameScope _scope73 = nameScope;
		NameScope _scope74 = nameScope;
		NameScope _scope75 = nameScope;
		NameScope _scope76 = nameScope;
		NameScope _scope77 = nameScope;
		NameScope _scope78 = nameScope;
		NameScope _scope79 = nameScope;
		NameScope _scope80 = nameScope;
		NameScope _scope81 = nameScope;
		NameScope _scope82 = nameScope;
		NameScope _scope83 = nameScope;
		NameScope _scope84 = nameScope;
		NameScope _scope85 = nameScope;
		NameScope _scope86 = nameScope;
		NameScope _scope87 = nameScope;
		NameScope _scope88 = nameScope;
		NameScope _scope89 = nameScope;
		NameScope _scope90 = nameScope;
		NameScope _scope91 = nameScope;
		NameScope _scope92 = nameScope;
		NameScope _scope93 = nameScope;
		NameScope _scope94 = nameScope;
		NameScope _scope95 = nameScope;
		NameScope _scope96 = nameScope;
		NameScope _scope97 = nameScope;
		NameScope _scope98 = nameScope;
		NameScope _scope99 = nameScope;
		NameScope _scope100 = nameScope;
		NameScope _scope101 = nameScope;
		NameScope _scope102 = nameScope;
		NameScope _scope103 = nameScope;
		NameScope _scope104 = nameScope;
		NameScope _scope105 = nameScope;
		NameScope _scope106 = nameScope;
		NameScope _scope107 = nameScope;
		NameScope _scope108 = nameScope;
		NameScope _scope109 = nameScope;
		NameScope _scope110 = nameScope;
		NameScope _scope111 = nameScope;
		NameScope _scope112 = nameScope;
		NameScope _scope113 = nameScope;
		NameScope _scope114 = nameScope;
		NameScope _scope115 = nameScope;
		NameScope _scope116 = nameScope;
		NameScope _scope117 = nameScope;
		NameScope _scope118 = nameScope;
		NameScope _scope119 = nameScope;
		NameScope _scope120 = nameScope;
		NameScope _scope121 = nameScope;
		NameScope _scope122 = nameScope;
		NameScope _scope123 = nameScope;
		NameScope _scope124 = nameScope;
		NameScope _scope125 = nameScope;
		NameScope _scope126 = nameScope;
		NameScope _scope127 = nameScope;
		NameScope _scope128 = nameScope;
		NameScope _scope129 = nameScope;
		NameScope _scope130 = nameScope;
		NameScope _scope131 = nameScope;
		NameScope _scope132 = nameScope;
		NameScope _scope133 = nameScope;
		NameScope _scope134 = nameScope;
		NameScope _scope135 = nameScope;
		NameScope _scope136 = nameScope;
		NameScope _scope137 = nameScope;
		NameScope _scope138 = nameScope;
		NameScope _scope139 = nameScope;
		NameScope _scope140 = nameScope;
		NameScope _scope141 = nameScope;
		NameScope _scope142 = nameScope;
		NameScope _scope143 = nameScope;
		NameScope _scope144 = nameScope;
		NameScope _scope145 = nameScope;
		NameScope _scope146 = nameScope;
		NameScope _scope147 = nameScope;
		NameScope _scope148 = nameScope;
		NameScope _scope149 = nameScope;
		NameScope _scope150 = nameScope;
		NameScope _scope151 = nameScope;
		NameScope _scope152 = nameScope;
		NameScope _scope153 = nameScope;
		object[] array2 = new object[0 + 11];
		array2[0] = dataTemplate;
		array2[1] = verticalStackLayout2;
		array2[2] = stackLayout2;
		array2[3] = border;
		array2[4] = stackLayout3;
		array2[5] = grid;
		array2[6] = border2;
		array2[7] = grid2;
		array2[8] = scrollView;
		array2[9] = grid3;
		array2[10] = voucher;
		object[] parentValues = array2;
		Voucher root = voucher;
		dataTemplate.LoadTemplate = () =>
		{
			NameScope nameScope2 = _scope0;
			NameScope nameScope3 = _scope1;
			NameScope nameScope4 = _scope2;
			NameScope nameScope5 = _scope3;
			NameScope nameScope6 = _scope4;
			NameScope nameScope7 = _scope5;
			NameScope nameScope8 = _scope6;
			NameScope nameScope9 = _scope7;
			NameScope nameScope10 = _scope8;
			NameScope nameScope11 = _scope9;
			NameScope nameScope12 = _scope10;
			NameScope nameScope13 = _scope11;
			NameScope nameScope14 = _scope12;
			NameScope nameScope15 = _scope13;
			NameScope nameScope16 = _scope14;
			NameScope nameScope17 = _scope15;
			NameScope nameScope18 = _scope16;
			NameScope nameScope19 = _scope17;
			NameScope nameScope20 = _scope18;
			NameScope nameScope21 = _scope19;
			NameScope nameScope22 = _scope20;
			NameScope nameScope23 = _scope21;
			NameScope nameScope24 = _scope22;
			NameScope nameScope25 = _scope23;
			NameScope nameScope26 = _scope24;
			NameScope nameScope27 = _scope25;
			NameScope nameScope28 = _scope26;
			NameScope nameScope29 = _scope27;
			NameScope nameScope30 = _scope28;
			NameScope nameScope31 = _scope29;
			NameScope nameScope32 = _scope30;
			NameScope nameScope33 = _scope31;
			NameScope nameScope34 = _scope32;
			NameScope nameScope35 = _scope33;
			NameScope nameScope36 = _scope34;
			NameScope nameScope37 = _scope35;
			NameScope nameScope38 = _scope36;
			NameScope nameScope39 = _scope37;
			NameScope nameScope40 = _scope38;
			NameScope nameScope41 = _scope39;
			NameScope nameScope42 = _scope40;
			NameScope nameScope43 = _scope41;
			NameScope nameScope44 = _scope42;
			NameScope nameScope45 = _scope43;
			NameScope nameScope46 = _scope44;
			NameScope nameScope47 = _scope45;
			NameScope nameScope48 = _scope46;
			NameScope nameScope49 = _scope47;
			NameScope nameScope50 = _scope48;
			NameScope nameScope51 = _scope49;
			NameScope nameScope52 = _scope50;
			NameScope nameScope53 = _scope51;
			NameScope nameScope54 = _scope52;
			NameScope nameScope55 = _scope53;
			NameScope nameScope56 = _scope54;
			NameScope nameScope57 = _scope55;
			NameScope nameScope58 = _scope56;
			NameScope nameScope59 = _scope57;
			NameScope nameScope60 = _scope58;
			NameScope nameScope61 = _scope59;
			NameScope nameScope62 = _scope60;
			NameScope nameScope63 = _scope61;
			NameScope nameScope64 = _scope62;
			NameScope nameScope65 = _scope63;
			NameScope nameScope66 = _scope64;
			NameScope nameScope67 = _scope65;
			NameScope nameScope68 = _scope66;
			NameScope nameScope69 = _scope67;
			NameScope nameScope70 = _scope68;
			NameScope nameScope71 = _scope69;
			NameScope nameScope72 = _scope70;
			NameScope nameScope73 = _scope71;
			NameScope nameScope74 = _scope72;
			NameScope nameScope75 = _scope73;
			NameScope nameScope76 = _scope74;
			NameScope nameScope77 = _scope75;
			NameScope nameScope78 = _scope76;
			NameScope nameScope79 = _scope77;
			NameScope nameScope80 = _scope78;
			NameScope nameScope81 = _scope79;
			NameScope nameScope82 = _scope80;
			NameScope nameScope83 = _scope81;
			NameScope nameScope84 = _scope82;
			NameScope nameScope85 = _scope83;
			NameScope nameScope86 = _scope84;
			NameScope nameScope87 = _scope85;
			NameScope nameScope88 = _scope86;
			NameScope nameScope89 = _scope87;
			NameScope nameScope90 = _scope88;
			NameScope nameScope91 = _scope89;
			NameScope nameScope92 = _scope90;
			NameScope nameScope93 = _scope91;
			NameScope nameScope94 = _scope92;
			NameScope nameScope95 = _scope93;
			NameScope nameScope96 = _scope94;
			NameScope nameScope97 = _scope95;
			NameScope nameScope98 = _scope96;
			NameScope nameScope99 = _scope97;
			NameScope nameScope100 = _scope98;
			NameScope nameScope101 = _scope99;
			NameScope nameScope102 = _scope100;
			NameScope nameScope103 = _scope101;
			NameScope nameScope104 = _scope102;
			NameScope nameScope105 = _scope103;
			NameScope nameScope106 = _scope104;
			NameScope nameScope107 = _scope105;
			NameScope nameScope108 = _scope106;
			NameScope nameScope109 = _scope107;
			NameScope nameScope110 = _scope108;
			NameScope nameScope111 = _scope109;
			NameScope nameScope112 = _scope110;
			NameScope nameScope113 = _scope111;
			NameScope nameScope114 = _scope112;
			NameScope nameScope115 = _scope113;
			NameScope nameScope116 = _scope114;
			NameScope nameScope117 = _scope115;
			NameScope nameScope118 = _scope116;
			NameScope nameScope119 = _scope117;
			NameScope nameScope120 = _scope118;
			NameScope nameScope121 = _scope119;
			NameScope nameScope122 = _scope120;
			NameScope nameScope123 = _scope121;
			NameScope nameScope124 = _scope122;
			NameScope nameScope125 = _scope123;
			NameScope nameScope126 = _scope124;
			NameScope nameScope127 = _scope125;
			NameScope nameScope128 = _scope126;
			NameScope nameScope129 = _scope127;
			NameScope nameScope130 = _scope128;
			NameScope nameScope131 = _scope129;
			NameScope nameScope132 = _scope130;
			NameScope nameScope133 = _scope131;
			NameScope nameScope134 = _scope132;
			NameScope nameScope135 = _scope133;
			NameScope nameScope136 = _scope134;
			NameScope nameScope137 = _scope135;
			NameScope nameScope138 = _scope136;
			NameScope nameScope139 = _scope137;
			NameScope nameScope140 = _scope138;
			NameScope nameScope141 = _scope139;
			NameScope nameScope142 = _scope140;
			NameScope nameScope143 = _scope141;
			NameScope nameScope144 = _scope142;
			NameScope nameScope145 = _scope143;
			NameScope nameScope146 = _scope144;
			NameScope nameScope147 = _scope145;
			NameScope nameScope148 = _scope146;
			NameScope nameScope149 = _scope147;
			NameScope nameScope150 = _scope148;
			NameScope nameScope151 = _scope149;
			NameScope nameScope152 = _scope150;
			NameScope nameScope153 = _scope151;
			NameScope nameScope154 = _scope152;
			NameScope nameScope155 = _scope153;
			BindingExtension bindingExtension15 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
			Label label4 = new Label();
			BindingExtension bindingExtension16 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
			Label label5 = new Label();
			Grid grid4 = new Grid();
			NameScope value3 = new NameScope();
			NameScope.SetNameScope(grid4, value3);
			label4.transientNamescope = value3;
			label5.transientNamescope = value3;
			grid4.SetValue(View.MarginProperty, new Thickness(20.0, 10.0));
			grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto)));
			grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			label4.SetValue(Grid.ColumnProperty, 0);
			bindingExtension15.Path = "Key";
			bindingExtension15.TypedBinding = new TypedBinding<KeyValueItem, string>((KeyValueItem P_0) => (P_0 != null) ? (P_0.Key, true) : default((string, bool)), (KeyValueItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Key = P_1;
				}
			}, new Tuple<Func<KeyValueItem, object>, string>[1]
			{
				new Tuple<Func<KeyValueItem, object>, string>((KeyValueItem P_0) => P_0, "Key")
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
			label4.SetBinding(Label.TextProperty, typedBinding15);
			label4.SetValue(Label.FontSizeProperty, 12.0);
			dynamicResourceExtension13.Key = "Default60";
			XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
			xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(117, 57)));
			DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider15);
			((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
			label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			label4.SetValue(Element.AutomationIdProperty, "LblKeySuccess-Voucher");
			grid4.Children.Add(label4);
			label5.SetValue(Grid.ColumnProperty, 1);
			bindingExtension16.Path = "Value";
			bindingExtension16.TypedBinding = new TypedBinding<KeyValueItem, string>((KeyValueItem P_0) => (P_0 != null) ? (P_0.Value, true) : default((string, bool)), (KeyValueItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Value = P_1;
				}
			}, new Tuple<Func<KeyValueItem, object>, string>[1]
			{
				new Tuple<Func<KeyValueItem, object>, string>((KeyValueItem P_0) => P_0, "Value")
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
			label5.SetBinding(Label.TextProperty, typedBinding16);
			label5.SetValue(Label.FontSizeProperty, 12.0);
			dynamicResourceExtension14.Key = "Default80";
			XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
			xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(126, 57)));
			DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider16);
			((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
			label5.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label5.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
			label5.SetValue(Element.AutomationIdProperty, "LblValueSuccess-Voucher");
			grid4.Children.Add(label5);
			return grid4;
		};
		verticalStackLayout2.SetValue(BindableLayout.ItemTemplateProperty, dataTemplate);
		stackLayout2.Children.Add(verticalStackLayout2);
		staticResourceExtension2.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 11];
		array3[0] = bindingExtension10;
		array3[1] = stackLayout;
		array3[2] = stackLayout2;
		array3[3] = border;
		array3[4] = stackLayout3;
		array3[5] = grid;
		array3[6] = border2;
		array3[7] = grid2;
		array3[8] = scrollView;
		array3[9] = grid3;
		array3[10] = voucher;
		object service2;
		xamlServiceProvider9.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[12]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope, nameScope
		}, voucher));
		xamlServiceProvider9.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider9.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(137, 41)));
		object converter2 = staticResourceExtension4.ProvideValue(xamlServiceProvider9);
		bindingExtension10.Converter = (IValueConverter)converter2;
		bindingExtension10.Path = "Success";
		bindingExtension10.TypedBinding = new TypedBinding<VoucherViewModel, bool>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.Success, true) : default((bool, bool)), (VoucherViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Success = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "Success")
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
		stackLayout.SetBinding(VisualElement.IsVisibleProperty, typedBinding10);
		stackLayout.SetValue(View.MarginProperty, new Thickness(20.0, 10.0));
		label3.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
		bindingExtension11.Path = "Message";
		bindingExtension11.TypedBinding = new TypedBinding<VoucherViewModel, string>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.Message, true) : default((string, bool)), (VoucherViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Message = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "Message")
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
		label3.SetBinding(Label.TextProperty, typedBinding11);
		dynamicResourceExtension8.Key = "Default60";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(141, 45)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label3.SetValue(Label.FontSizeProperty, 14.0);
		label3.SetValue(Label.LineHeightProperty, 1.5);
		label3.SetValue(Element.AutomationIdProperty, "LblMessageError-Voucher");
		stackLayout.Children.Add(label3);
		stackLayout2.Children.Add(stackLayout);
		border.SetValue(Border.ContentProperty, stackLayout2);
		stackLayout3.Children.Add(border);
		grid.Children.Add(stackLayout3);
		stackLayout4.SetValue(Grid.RowProperty, 1);
		bindingExtension12.Path = "ShowActions";
		bindingExtension12.TypedBinding = new TypedBinding<VoucherViewModel, bool>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.ShowActions, true) : default((bool, bool)), (VoucherViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ShowActions = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "ShowActions")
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
		stackLayout4.SetBinding(VisualElement.IsVisibleProperty, typedBinding12);
		stackLayout4.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout4.SetValue(View.MarginProperty, new Thickness(20.0));
		stackLayout4.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		bindingExtension13.Path = "Success";
		bindingExtension13.TypedBinding = new TypedBinding<VoucherViewModel, bool>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.Success, true) : default((bool, bool)), (VoucherViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Success = P_1;
			}
		}, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "Success")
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
		button.SetBinding(VisualElement.IsVisibleProperty, typedBinding13);
		button.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension9.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(163, 35)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource9.Key);
		dynamicResourceExtension10.Key = "LBTS";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(164, 35)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource10.Key);
		button.Clicked += voucher.ShareButton_Clicked;
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnShare-Vouher");
		stackLayout4.Children.Add(button);
		button2.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension11.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(171, 35)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource11.Key);
		dynamicResourceExtension12.Key = "LBTF";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(172, 35)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource12.Key);
		bindingExtension14.Path = "FinalizeCommand";
		bindingExtension14.TypedBinding = new TypedBinding<VoucherViewModel, IAsyncRelayCommand>((VoucherViewModel P_0) => (P_0 != null) ? (P_0.FinalizeCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<VoucherViewModel, object>, string>[1]
		{
			new Tuple<Func<VoucherViewModel, object>, string>((VoucherViewModel P_0) => P_0, "FinalizeCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding14);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button2.SetValue(View.VerticalOptionsProperty, LayoutOptions.EndAndExpand);
		button2.SetValue(Element.AutomationIdProperty, "BtnFinish-Vouher");
		stackLayout4.Children.Add(button2);
		grid.Children.Add(stackLayout4);
		border2.SetValue(Border.ContentProperty, grid);
		grid2.Children.Add(border2);
		scrollView.Content = grid2;
		grid3.Children.Add(scrollView);
		voucher.SetValue(ContentPage.ContentProperty, grid3);
	}
}
