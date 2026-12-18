using Colibri.App.Helpers;

namespace Colibri.App.Models.Popups;

public class AlertPopupConfig
{
	private string _actionText;

	public string Title { get; set; }

	public string Message { get; set; }

	public string Icon { get; set; }

	public string ActionText
	{
		get
		{
			if (!string.IsNullOrWhiteSpace(_actionText))
			{
				return _actionText;
			}
			return GetDefaultActionText();
		}
		set
		{
			_actionText = value;
		}
	}

	public string CancelText { get; set; }

	public bool IsConfirmation { get; set; }

	public bool HasIcon => !string.IsNullOrWhiteSpace(Icon);

	public bool HasTitle => !string.IsNullOrWhiteSpace(Title);

	public bool HasMessage => !string.IsNullOrWhiteSpace(Message);

	public bool HasCancelButton
	{
		get
		{
			if (IsConfirmation)
			{
				return !string.IsNullOrWhiteSpace(CancelText);
			}
			return false;
		}
	}

	private static string GetDefaultActionText()
	{
		string copy = TextResourceProvider.GetCopy("BNTA");
		if (!string.IsNullOrWhiteSpace(copy))
		{
			return copy;
		}
		return "Aceptar";
	}
}
