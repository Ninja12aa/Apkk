using System;
using System.Globalization;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls.Converters;

public class EnumToBoolConverter : IValueConverter
{
	public object Convert(object value, Type targetType, object parameter, CultureInfo culture)
	{
		if (value == null || parameter == null)
		{
			return false;
		}
		string text = parameter.ToString();
		if (text.Contains(','))
		{
			string[] array = text.Split(',');
			string[] array2 = array;
			foreach (string text2 in array2)
			{
				if (Enum.TryParse(value.GetType(), text2.Trim(), out object result) && value.Equals(result))
				{
					return true;
				}
			}
			return false;
		}
		if (Enum.TryParse(value.GetType(), text, out object result2))
		{
			return value.Equals(result2);
		}
		return false;
	}

	public object ConvertBack(object value, Type targetType, object parameter, CultureInfo culture)
	{
		throw new NotImplementedException();
	}
}
