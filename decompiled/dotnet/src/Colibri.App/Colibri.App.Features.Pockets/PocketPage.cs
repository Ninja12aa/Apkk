using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Image;
using Colibri.App.Controls.List;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Pockets;
using FFImageLoading.Maui;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Pockets;

[XamlFilePath("Features/Pockets/PocketPage.xaml")]
public class PocketPage : BasePage
{
	private bool _shouldClearCurrentPocket;

	public PocketPage(PocketViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	protected override void OnAppearing()
	{
		base.OnAppearing();
		if (Shell.Current != null)
		{
			Shell.Current.Navigating += OnShellNavigating;
		}
	}

	protected override void OnDisappearing()
	{
		if (BindingContext is PocketViewModel pocketViewModel && _shouldClearCurrentPocket)
		{
			pocketViewModel.CurrentAccount.CurrentPocket = null;
		}
		_shouldClearCurrentPocket = false;
		if (Shell.Current != null)
		{
			Shell.Current.Navigating -= OnShellNavigating;
		}
		base.OnDisappearing();
	}

	private void OnShellNavigating(object sender, ShellNavigatingEventArgs e)
	{
		ShellNavigationSource source = e.Source;
		bool shouldClearCurrentPocket = (uint)(source - 2) <= 1u;
		_shouldClearCurrentPocket = shouldClearCurrentPocket;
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
		BindingExtension bindingExtension = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		BindingExtension bindingExtension2 = new BindingExtension();
		CustomCachedImage customCachedImage = new CustomCachedImage();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label2 = new Label();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label3 = new Label();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label4 = new Label();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		Label label5 = new Label();
		HorizontalStackLayout horizontalStackLayout = new HorizontalStackLayout();
		string value = "\uf054";
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		FontImageSource fontImageSource = new FontImageSource();
		Image image = new Image();
		Grid grid = new Grid();
		Border border = new Border();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Label label6 = new Label();
		BindingExtension bindingExtension7 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Label label7 = new Label();
		Grid grid2 = new Grid();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		BindingExtension bindingExtension8 = new BindingExtension();
		ActionList actionList = new ActionList();
		StackLayout stackLayout = new StackLayout();
		BoxView boxView2 = new BoxView();
		Grid grid3 = new Grid();
		Border border2 = new Border();
		Grid grid4 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid5 = new Grid();
		PocketPage pocketPage;
		NameScope value2 = (NameScope)(NameScope.GetNameScope(pocketPage = this) ?? new NameScope());
		NameScope.SetNameScope(pocketPage, value2);
		grid5.transientNamescope = value2;
		customNavBar.transientNamescope = value2;
		scrollView.transientNamescope = value2;
		grid4.transientNamescope = value2;
		label.transientNamescope = value2;
		border.transientNamescope = value2;
		grid.transientNamescope = value2;
		tapGestureRecognizer.transientNamescope = value2;
		customCachedImage.transientNamescope = value2;
		label2.transientNamescope = value2;
		horizontalStackLayout.transientNamescope = value2;
		label3.transientNamescope = value2;
		label4.transientNamescope = value2;
		label5.transientNamescope = value2;
		image.transientNamescope = value2;
		fontImageSource.transientNamescope = value2;
		border2.transientNamescope = value2;
		grid3.transientNamescope = value2;
		grid2.transientNamescope = value2;
		label6.transientNamescope = value2;
		label7.transientNamescope = value2;
		boxView.transientNamescope = value2;
		stackLayout.transientNamescope = value2;
		actionList.transientNamescope = value2;
		boxView2.transientNamescope = value2;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)pocketPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid5.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid5.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(21, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid4).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "BNTMM";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(24, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(27, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-MyPockets");
		grid4.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		border.SetValue(View.MarginProperty, new Thickness(18.0, 0.0));
		dynamicResourceExtension5.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(35, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource5.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(Border.PaddingProperty, new Thickness(15.0));
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(Grid.ColumnSpacingProperty, 10.0);
		bindingExtension.Path = "SelectPocketCommand";
		bindingExtension.TypedBinding = new TypedBinding<PocketViewModel, ICommand>((PocketViewModel P_0) => (P_0 != null) ? (P_0.SelectPocketCommand, true) : default((ICommand, bool)), (PocketViewModel P_0, ICommand P_1) =>
		{
			if (P_0 != null)
			{
				P_0.SelectPocketCommand = P_1;
			}
		}, new Tuple<Func<PocketViewModel, object>, string>[1]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "SelectPocketCommand")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding);
		grid.GestureRecognizers.Add(tapGestureRecognizer);
		customCachedImage.SetValue(Grid.ColumnProperty, 0);
		bindingExtension2.Path = "CurrentPocket.ImagePocketSmall";
		bindingExtension2.TypedBinding = new TypedBinding<PocketViewModel, string>((PocketViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					return (((Pocket)obj).ImagePocketSmall, true);
				}
			}
			return ((string, bool))default;
		}, (PocketViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					((Pocket)obj).ImagePocketSmall = P_1;
				}
			}
		}, new Tuple<Func<PocketViewModel, object>, string>[2]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "CurrentPocket"),
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0.CurrentPocket, "ImagePocketSmall")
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
		customCachedImage.SetBinding(CachedImage.SourceProperty, typedBinding2);
		customCachedImage.SetValue(VisualElement.HeightRequestProperty, 48.0);
		customCachedImage.SetValue(VisualElement.WidthRequestProperty, 48.0);
		customCachedImage.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		customCachedImage.SetValue(CachedImage.ErrorPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
		customCachedImage.SetValue(CachedImage.LoadingPlaceholderProperty, new FFImageLoading.Maui.ImageSourceConverter().ConvertFromInvariantString("default.png"));
		grid.Children.Add(customCachedImage);
		label2.SetValue(Grid.ColumnProperty, 1);
		bindingExtension3.Path = "CurrentPocket.Description";
		bindingExtension3.TypedBinding = new TypedBinding<PocketViewModel, string>((PocketViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					return (((Pocket)obj).Description, true);
				}
			}
			return ((string, bool))default;
		}, (PocketViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					((Pocket)obj).Description = P_1;
				}
			}
		}, new Tuple<Func<PocketViewModel, object>, string>[2]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "CurrentPocket"),
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0.CurrentPocket, "Description")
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
		label2.SetBinding(Label.TextProperty, typedBinding3);
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label2.SetValue(Label.FontSizeProperty, 16.0);
		dynamicResourceExtension6.Key = "Default100";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(54, 29)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label2.SetValue(VisualElement.MaximumWidthRequestProperty, 120.0);
		label2.SetValue(Element.AutomationIdProperty, "LblPocketDescription-MyPockets");
		grid.Children.Add(label2);
		horizontalStackLayout.SetValue(Grid.ColumnProperty, 2);
		horizontalStackLayout.SetValue(StackBase.SpacingProperty, 5.0);
		horizontalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension4.Path = "CurrentPocket.CurrencySymbol";
		bindingExtension4.TypedBinding = new TypedBinding<PocketViewModel, string>((PocketViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					return (((Pocket)obj).CurrencySymbol, true);
				}
			}
			return ((string, bool))default;
		}, (PocketViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					((Pocket)obj).CurrencySymbol = P_1;
				}
			}
		}, new Tuple<Func<PocketViewModel, object>, string>[2]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "CurrentPocket"),
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0.CurrentPocket, "CurrencySymbol")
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
		label3.SetBinding(Label.TextProperty, typedBinding4);
		label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label3.SetValue(Label.FontSizeProperty, 16.0);
		dynamicResourceExtension7.Key = "Default100";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(69, 33)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		horizontalStackLayout.Children.Add(label3);
		bindingExtension5.Path = "CurrentPocket.BalanceLabel";
		bindingExtension5.TypedBinding = new TypedBinding<PocketViewModel, string>((PocketViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					return (((Pocket)obj).BalanceLabel, true);
				}
			}
			return ((string, bool))default;
		}, null, new Tuple<Func<PocketViewModel, object>, string>[2]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "CurrentPocket"),
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0.CurrentPocket, "BalanceLabel")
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
		label4.SetBinding(Label.TextProperty, typedBinding5);
		label4.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label4.SetValue(Label.FontSizeProperty, 16.0);
		dynamicResourceExtension8.Key = "Default100";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(74, 33)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		horizontalStackLayout.Children.Add(label4);
		bindingExtension6.Path = "CurrentPocket.CurrencyCode";
		bindingExtension6.TypedBinding = new TypedBinding<PocketViewModel, string>((PocketViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					return (((Pocket)obj).CurrencyCode, true);
				}
			}
			return ((string, bool))default;
		}, (PocketViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					((Pocket)obj).CurrencyCode = P_1;
				}
			}
		}, new Tuple<Func<PocketViewModel, object>, string>[2]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "CurrentPocket"),
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0.CurrentPocket, "CurrencyCode")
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
		label5.SetBinding(Label.TextProperty, typedBinding6);
		label5.SetValue(Label.FontSizeProperty, 16.0);
		label5.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension9.Key = "Default100";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(79, 33)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
		label5.SetValue(Element.AutomationIdProperty, "LblPocketCurrency-MyPockets");
		horizontalStackLayout.Children.Add(label5);
		grid.Children.Add(horizontalStackLayout);
		image.SetValue(Grid.ColumnProperty, 3);
		image.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		image.SetValue(VisualElement.HeightRequestProperty, 24.0);
		image.SetValue(VisualElement.WidthRequestProperty, 24.0);
		fontImageSource.SetValue(FontImageSource.FontFamilyProperty, "FASolid");
		fontImageSource.SetValue(FontImageSource.GlyphProperty, value);
		dynamicResourceExtension10.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(92, 37)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)fontImageSource).SetDynamicResource(FontImageSource.ColorProperty, dynamicResource10.Key);
		fontImageSource.SetValue(FontImageSource.SizeProperty, 22.0);
		image.SetValue(Image.SourceProperty, fontImageSource);
		grid.Children.Add(image);
		border.SetValue(Border.ContentProperty, grid);
		grid4.Children.Add(border);
		border2.SetValue(Grid.RowProperty, 2);
		dynamicResourceExtension11.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(105, 21)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)border2).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource11.Key);
		border2.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border2.SetValue(Border.PaddingProperty, new Thickness(18.0));
		border2.SetValue(View.MarginProperty, new Thickness(18.0, 15.0, 18.0, 0.0));
		border2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Fill);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid2.SetValue(Grid.RowProperty, 0);
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid2.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label6.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension12.Key = "LBTSA";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(118, 33)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource12.Key);
		label6.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension13.Key = "Default60";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(120, 33)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
		label6.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		label6.SetValue(Label.FontSizeProperty, 16.0);
		label6.SetValue(Element.AutomationIdProperty, "LblBalanceInfo-MyPockets");
		grid2.Children.Add(label6);
		label7.SetValue(Grid.ColumnProperty, 1);
		bindingExtension7.Path = "CurrentPocket.DateFormatted";
		bindingExtension7.TypedBinding = new TypedBinding<PocketViewModel, string>((PocketViewModel P_0) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					return (((Pocket)obj).DateFormatted, true);
				}
			}
			return ((string, bool))default;
		}, (PocketViewModel P_0, string P_1) =>
		{
			object obj = P_0;
			if (obj != null)
			{
				obj = ((PocketViewModel)obj).CurrentPocket;
				if (obj != null)
				{
					((Pocket)obj).DateFormatted = P_1;
				}
			}
		}, new Tuple<Func<PocketViewModel, object>, string>[2]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "CurrentPocket"),
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0.CurrentPocket, "DateFormatted")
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
		label7.SetBinding(Label.TextProperty, typedBinding7);
		label7.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label7.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension14.Key = "Default60";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(129, 33)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
		label7.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label7.SetValue(Label.FontSizeProperty, 18.0);
		label7.SetValue(Element.AutomationIdProperty, "LblBalanceUpdateTime-MyPockets");
		grid2.Children.Add(label7);
		grid3.Children.Add(grid2);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(View.MarginProperty, new Thickness(0.0));
		dynamicResourceExtension15.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(138, 29)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource15.Key);
		grid3.Children.Add(boxView);
		stackLayout.SetValue(Grid.RowProperty, 2);
		stackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		actionList.SetValue(View.MarginProperty, new Thickness(0.0));
		bindingExtension8.Path = "ItemSource";
		bindingExtension8.TypedBinding = new TypedBinding<PocketViewModel, IEnumerable<ActionItem>>((PocketViewModel P_0) => (P_0 != null) ? (P_0.ItemSource, true) : default((IEnumerable<ActionItem>, bool)), (PocketViewModel P_0, IEnumerable<ActionItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ItemSource = P_1;
			}
		}, new Tuple<Func<PocketViewModel, object>, string>[1]
		{
			new Tuple<Func<PocketViewModel, object>, string>((PocketViewModel P_0) => P_0, "ItemSource")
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
		actionList.SetBinding(ActionList.ItemSourceProperty, typedBinding8);
		stackLayout.Children.Add(actionList);
		grid3.Children.Add(stackLayout);
		boxView2.SetValue(Grid.RowProperty, 3);
		boxView2.SetValue(BoxView.ColorProperty, Colors.Transparent);
		grid3.Children.Add(boxView2);
		border2.SetValue(Border.ContentProperty, grid3);
		grid4.Children.Add(border2);
		scrollView.Content = grid4;
		grid5.Children.Add(scrollView);
		pocketPage.SetValue(ContentPage.ContentProperty, grid5);
	}
}
