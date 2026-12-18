using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;

namespace Colibri.App;

[XamlFilePath("MainPage.xaml")]
public class MainPage : ContentPage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Button CounterBtn;

	public MainPage()
	{
		InitializeComponent();
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("CounterBtn")]
	private void InitializeComponent()
	{
		Image image = new Image();
		Label label = new Label();
		Label label2 = new Label();
		Button button = new Button();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		ScrollView scrollView = new ScrollView();
		MainPage mainPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(mainPage = this) ?? new NameScope());
		NameScope.SetNameScope(mainPage, nameScope);
		scrollView.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		image.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CounterBtn", (object)button);
		if (button.StyleId == null)
		{
			button.StyleId = "CounterBtn";
		}
		CounterBtn = button;
		verticalStackLayout.SetValue(StackBase.SpacingProperty, 25.0);
		verticalStackLayout.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(30.0, 0.0));
		verticalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		image.SetValue(SemanticProperties.DescriptionProperty, "Cute dot net bot waving hi to you!");
		image.SetValue(VisualElement.HeightRequestProperty, 200.0);
		image.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout.Children.Add(image);
		label.SetValue(Label.TextProperty, "Hello, World!");
		label.SetValue(SemanticProperties.HeadingLevelProperty, SemanticHeadingLevel.Level1);
		label.SetValue(Label.FontSizeProperty, 32.0);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout.Children.Add(label);
		label2.SetValue(Label.TextProperty, "Welcome to .NET Multi-platform App UI");
		label2.SetValue(SemanticProperties.HeadingLevelProperty, SemanticHeadingLevel.Level2);
		label2.SetValue(SemanticProperties.DescriptionProperty, "Welcome to dot net Multi platform App U I");
		label2.SetValue(Label.FontSizeProperty, 18.0);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout.Children.Add(label2);
		button.SetValue(Button.TextProperty, "Click me");
		button.SetValue(SemanticProperties.HintProperty, "Counts the number of times you click");
		button.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		verticalStackLayout.Children.Add(button);
		scrollView.Content = verticalStackLayout;
		mainPage.SetValue(ContentPage.ContentProperty, scrollView);
	}
}
