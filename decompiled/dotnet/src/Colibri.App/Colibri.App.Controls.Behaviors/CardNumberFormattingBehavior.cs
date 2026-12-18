using System.Linq;
using AndroidX.AppCompat.Widget;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Handlers;

namespace Colibri.App.Controls.Behaviors;

public class CardNumberFormattingBehavior : Behavior<Entry>
{
	private bool _isUpdating;

	protected override void OnAttachedTo(Entry entry)
	{
		entry.TextChanged += OnEntryTextChanged;
		base.OnAttachedTo(entry);
	}

	protected override void OnDetachingFrom(Entry entry)
	{
		entry.TextChanged -= OnEntryTextChanged;
		base.OnDetachingFrom(entry);
	}

	private void OnEntryTextChanged(object sender, TextChangedEventArgs e)
	{
		if (_isUpdating)
		{
			return;
		}
		AppCompatEditText appCompatEditText = ((((Entry)sender).Handler is EntryHandler entryHandler) ? entryHandler.PlatformView : null);
		if (appCompatEditText != null)
		{
			appCompatEditText.EmojiCompatEnabled = false;
			if (((Entry)sender).Text != null)
			{
				appCompatEditText.SetTextKeepState(((Entry)sender).Text);
			}
		}
		if (!(sender is Entry entry))
		{
			return;
		}
		string newTextValue = e.NewTextValue;
		if (!string.IsNullOrEmpty(newTextValue))
		{
			string text = SetText(newTextValue);
			if (text != newTextValue)
			{
				_isUpdating = true;
				entry.Text = text;
				_isUpdating = false;
			}
			((Entry)sender).CursorPosition = ((Entry)sender).Text.Length;
		}
	}

	private string SetText(string text)
	{
		string text2 = new string(text.Where(char.IsDigit).ToArray());
		if (text2.Length > 16)
		{
			text2 = text2.Substring(0, 16);
		}
		string text3 = "";
		for (int i = 0; i < text2.Length; i++)
		{
			if (i > 0 && i % 4 == 0)
			{
				text3 += " ";
			}
			text3 += text2[i];
		}
		return text3;
	}
}
