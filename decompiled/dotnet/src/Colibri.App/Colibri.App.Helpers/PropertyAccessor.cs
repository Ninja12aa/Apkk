using System;
using System.Reflection;

namespace Colibri.App.Helpers;

public static class PropertyAccessor
{
	public static object? GetPropertyValue(object obj, string propertyName)
	{
		ArgumentNullException.ThrowIfNull(obj, "obj");
		ArgumentException.ThrowIfNullOrWhiteSpace(propertyName, "propertyName");
		PropertyInfo property = obj.GetType().GetProperty(propertyName);
		if (property == null)
		{
			throw new ArgumentException($"Property '{propertyName}' not found on type '{obj.GetType().Name}'.", "propertyName");
		}
		return property.GetValue(obj, null);
	}
}
