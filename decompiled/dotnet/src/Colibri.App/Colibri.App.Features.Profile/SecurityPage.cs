using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Controls;
using Colibri.App.ViewModels.Profile;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Profile;

[XamlFilePath("Features/Profile/SecurityPage.xaml")]
public class SecurityPage : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Switch SwtEnableBiometrics;

	public SecurityPage(SecurityViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("SwtEnableBiometrics")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label2 = new Label();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Switch obj = new Switch();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		BoxView boxView2 = new BoxView();
		Grid grid2 = new Grid();
		Border border = new Border();
		ScrollView scrollView = new ScrollView();
		Grid grid3 = new Grid();
		SecurityPage securityPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(securityPage = this) ?? new NameScope());
		NameScope.SetNameScope(securityPage, nameScope);
		grid3.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		obj.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("SwtEnableBiometrics", (object)obj);
		if (obj.StyleId == null)
		{
			obj.StyleId = "SwtEnableBiometrics";
		}
		boxView2.transientNamescope = nameScope;
		SwtEnableBiometrics = obj;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)securityPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid3.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(17, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource2.Key);
		border.SetValue(View.MarginProperty, new Thickness(18.0));
		border.SetValue(Border.PaddingProperty, new Thickness(15.0));
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "LBL_OP_SECURITY";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(25, 25)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 25)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-Controls");
		grid2.Children.Add(label);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension5.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(35, 25)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource5.Key);
		boxView.SetValue(View.MarginProperty, new Thickness(1.0));
		grid2.Children.Add(boxView);
		grid.SetValue(Grid.RowProperty, 2);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid.SetValue(Grid.ColumnSpanProperty, 2);
		label2.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension6.Key = "LBL_OP_BIOMETRICS";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(43, 33)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource6.Key);
		label2.SetValue(Label.FontSizeProperty, 14.0);
		dynamicResourceExtension7.Key = "Default100";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(45, 33)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label2.SetValue(Label.PaddingProperty, new Thickness(0.0, 20.0));
		label2.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(Element.AutomationIdProperty, "LblEnableBiometrics-Profile");
		grid.Children.Add(label2);
		obj.SetValue(Grid.ColumnProperty, 1);
		bindingExtension.Path = "BiometricsIsToggled";
		bindingExtension.TypedBinding = new TypedBinding<SecurityViewModel, bool>((SecurityViewModel P_0) => (P_0 != null) ? (P_0.BiometricsIsToggled, true) : default((bool, bool)), (SecurityViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.BiometricsIsToggled = P_1;
			}
		}, new Tuple<Func<SecurityViewModel, object>, string>[1]
		{
			new Tuple<Func<SecurityViewModel, object>, string>((SecurityViewModel P_0) => P_0, "BiometricsIsToggled")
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
		obj.SetBinding(Switch.IsToggledProperty, typedBinding);
		obj.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		obj.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		obj.SetValue(View.MarginProperty, new Thickness(0.0, -20.0));
		dynamicResourceExtension8.Key = "SwitchPrimaryStyle";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(57, 33)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)obj).SetDynamicResource(VisualElement.StyleProperty, dynamicResource8.Key);
		obj.SetValue(Element.AutomationIdProperty, "SwtOnBiometrics-Security");
		grid.Children.Add(obj);
		grid2.Children.Add(grid);
		boxView2.SetValue(Grid.RowProperty, 4);
		boxView2.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension9.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(64, 25)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)boxView2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource9.Key);
		boxView2.SetValue(View.MarginProperty, new Thickness(1.0));
		grid2.Children.Add(boxView2);
		border.SetValue(Border.ContentProperty, grid2);
		scrollView.Content = border;
		grid3.Children.Add(scrollView);
		securityPage.SetValue(ContentPage.ContentProperty, grid3);
	}
}
