using Microsoft.Maui.Controls;

namespace Colibri.App.Controls.RadioButton;

public class CustomRadioButton : Microsoft.Maui.Controls.RadioButton
{
	public static readonly BindableProperty CustomContentProperty = BindableProperty.Create("CustomContent", typeof(string), typeof(CustomRadioButton), string.Empty, BindingMode.OneWay, null, CustomContentPropertyChanged);

	public string CustomContent
	{
		get
		{
			return (string)GetValue(CustomContentProperty);
		}
		set
		{
			SetValue(CustomContentProperty, value);
			OnPropertyChanged("CustomContent");
		}
	}

	private static void CustomContentPropertyChanged(BindableObject bindable, object oldValue, object newValue)
	{
		CustomRadioButton control = (CustomRadioButton)bindable;
		ConfigurePlatformSpecificProperties(control);
	}

	private static void ConfigurePlatformSpecificProperties(CustomRadioButton control)
	{
		control.Content = control.CustomContent;
	}
}
