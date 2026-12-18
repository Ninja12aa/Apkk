using System;
using AndroidX.AppCompat.Widget;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Handlers;

namespace Colibri.App.Controls.Behaviors;

public class AmountValidationBehavior : Behavior<Entry>
{
	public static readonly BindableProperty MinimumValueProperty = BindableProperty.Create("MinimumValue", typeof(decimal), typeof(AmountValidationBehavior));

	public static readonly BindableProperty MaximumValueProperty = BindableProperty.Create("MaximumValue", typeof(decimal), typeof(AmountValidationBehavior));

	public static readonly BindableProperty DecimalPlacesProperty = BindableProperty.Create("DecimalPlaces", typeof(int), typeof(AmountValidationBehavior), 0);

	private decimal LastValidAmount { get; set; }

	public decimal MinimumValue
	{
		get
		{
			return (decimal)GetValue(MinimumValueProperty);
		}
		set
		{
			SetValue(MinimumValueProperty, value);
		}
	}

	public decimal MaximumValue
	{
		get
		{
			return (decimal)GetValue(MaximumValueProperty);
		}
		set
		{
			SetValue(MaximumValueProperty, value);
		}
	}

	public int DecimalPlaces
	{
		get
		{
			return (int)GetValue(DecimalPlacesProperty);
		}
		set
		{
			SetValue(DecimalPlacesProperty, value);
		}
	}

	protected override void OnAttachedTo(Entry bindable)
	{
		bindable.TextChanged += Bindable_TextChanged;
		base.OnAttachedTo(bindable);
	}

	protected override void OnDetachingFrom(Entry bindable)
	{
		bindable.TextChanged -= Bindable_TextChanged;
		base.OnDetachingFrom(bindable);
	}

	private void Bindable_TextChanged(object sender, TextChangedEventArgs e)
	{
		AppCompatEditText appCompatEditText = ((((Entry)sender).Handler is EntryHandler entryHandler) ? entryHandler.PlatformView : null);
		if (appCompatEditText != null)
		{
			appCompatEditText.EmojiCompatEnabled = false;
			if (((Entry)sender).Text != null)
			{
				appCompatEditText.SetTextKeepState(((Entry)sender).Text);
			}
		}
		if (!string.IsNullOrEmpty(e.NewTextValue))
		{
			if (!int.TryParse(e.NewTextValue, out var result) || result <= 0)
			{
				((Entry)sender).Text = SetAmountText(e.NewTextValue);
				((Entry)sender).CursorPosition = ((Entry)sender).Text.Length;
			}
		}
		else
		{
			((Entry)sender).Text = null;
		}
	}

	private string SetAmountText(string text)
	{
		if (string.IsNullOrWhiteSpace(text))
		{
			return null;
		}
		decimal maximumValue = MaximumValue;
		decimal num = AmountParse(text);
		num = (LastValidAmount = ((num > maximumValue) ? LastValidAmount : num));
		return $"{num:#,##0.#0}";
	}

	private static decimal AmountParse(string amount)
	{
		if (amount == null)
		{
			return 0m;
		}
		decimal result = 0m;
		decimal num = 0.01m;
		try
		{
			for (int num2 = amount.Length - 1; num2 >= 0; num2--)
			{
				if (char.IsDigit(amount[num2]))
				{
					result += (decimal)(amount[num2] - 48) * num;
					num *= 10m;
				}
			}
			return result;
		}
		catch (OverflowException)
		{
			return 0m;
		}
	}
}
