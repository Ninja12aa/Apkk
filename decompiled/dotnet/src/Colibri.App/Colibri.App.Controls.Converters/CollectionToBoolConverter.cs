using System;
using System.Collections;
using System.Globalization;
using System.Linq;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls.Converters;

public class CollectionToBoolConverter : IValueConverter
{
	public object Convert(object value, Type targetType, object parameter, CultureInfo culture)
	{
		if (value == null)
		{
			return false;
		}
		if (value is IEnumerable enumerable)
		{
			return enumerable.Cast<object>().Any();
		}
		return false;
	}

	public object ConvertBack(object value, Type targetType, object parameter, CultureInfo culture)
	{
		throw new NotImplementedException();
	}
}
