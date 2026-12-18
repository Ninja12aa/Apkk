using Microsoft.Maui.Controls;

namespace Colibri.App.Controls.Behaviors;

public class MaxLengthBehavior : Behavior<Entry>
{
	public static readonly BindableProperty MaxLengthProperty = BindableProperty.Create("MaxLength", typeof(int), typeof(MaxLengthBehavior), 0);

	public int MaxLength
	{
		get
		{
			return (int)GetValue(MaxLengthProperty);
		}
		set
		{
			SetValue(MaxLengthProperty, value);
		}
	}

	protected override void OnAttachedTo(Entry bindable)
	{
		bindable.TextChanged += OnTextChanged;
		base.OnAttachedTo(bindable);
	}

	protected override void OnDetachingFrom(Entry bindable)
	{
		bindable.TextChanged -= OnTextChanged;
		base.OnDetachingFrom(bindable);
	}

	private void OnTextChanged(object sender, TextChangedEventArgs e)
	{
		if (sender is Entry entry && !string.IsNullOrEmpty(e.NewTextValue) && MaxLength > 0 && e.NewTextValue.Length > MaxLength)
		{
			string text = e.NewTextValue.Substring(0, MaxLength);
			entry.Text = text;
		}
	}
}
