namespace Colibri.App.Models;

public static class FontAwesomeIcons
{
	public const string ChevronLeft = "\uf053";

	public const string ChevronRight = "\uf054";

	public const string ChevronDown = "\uf078";

	public const string ArrowLeftLong = "\uf177";

	public const string Eye = "\uf06e";

	public const string EyeSlash = "\uf070";

	public const string HomeTab = "\uf015";

	public const string CardsTab = "\uf09d";

	public const string ProfileTab = "\uf007";

	public const string PenEdit = "\uf044";

	public const string CircleXFill = "\uf057";

	public const string ArrowRightLeftFill = "\uf0ec";

	public const string SecurityFill = "\uf2f7";

	public const string MoneyBillTransferFill = "\ue528";

	public const string FileInvoiceFill = "\uf570";

	public const string ShareNodes = "\uf1e0";

	public const string CheckCircle = "\uf058";

	public const string ExclamationCircle = "\uf06a";

	public const string NoDef = "\ue1fe";

	public const string XMarkCircle = "\uf057";

	public const string CircleInfo = "\uf05a";

	public const string CircleExclamation = "\uf06a";

	public const string CreditCard = "\uf09d";

	public const string UnlockKeyhole = "\uf13e";

	public const string HandHoldingDollar = "\ue621";

	public const string Sliders = "\uf1de";

	public const string CartShopping = "\uf07a";

	public const string MoneyBills = "\ue1f3";

	public const string Ban = "\uf05e";

	public const string Suitcase = "\uf0f2";

	public const string Utensils = "\uf2e7";

	public const string Film = "\uf008";

	public const string SquareParking = "\uf540";

	public const string GasPump = "\uf52f";

	public const string Building = "\uf1ad";

	public const string Hotel = "\uf594";

	public const string Road = "\uf018";

	public const string Car = "\uf1b9";

	public const string Shop = "\uf54f";

	public const string Store = "\uf54e";

	public const string Wifi = "\uf1eb";

	public const string Plane = "\uf072";

	public const string Bus = "\uf207";

	public const string RotateRight = "\uf2f9";

	public const string Copy = "\uf0c5";

	public const string QuestionCircle = "\uf059";

	public const string Camera = "\uf030";

	public const string FolderOpen = "\uf07c";

	public const string FaceId = "\ue2ff";

	public const string Fingerprint = "\uf577";

	public const string FileLines = "\uf15c";

	public static string GetIcon(string name)
	{
		return name switch
		{
			"ChevronRight" => "\uf054", 
			"ArrowRightLeftFill" => "\uf0ec", 
			"SecurityFill" => "\uf2f7", 
			"MoneyBillTransferFill" => "\ue528", 
			"FileInvoiceFill" => "\uf570", 
			"ShareNodes" => "\uf1e0", 
			"CheckCircle" => "\uf058", 
			"ExclamationCircle" => "\uf06a", 
			"XMarkCircle" => "\uf057", 
			"CircleInfo" => "\uf05a", 
			"CircleExclamation" => "\uf06a", 
			"ChevronDown" => "\uf078", 
			"CreditCard" => "\uf09d", 
			"UnlockKeyhole" => "\uf13e", 
			"HandHoldingDollar" => "\ue621", 
			"Sliders" => "\uf1de", 
			"cart-shopping" => "\uf07a", 
			"money-bills" => "\ue1f3", 
			"ban" => "\uf05e", 
			"suitcase" => "\uf0f2", 
			"utensils" => "\uf2e7", 
			"film" => "\uf008", 
			"square-parking" => "\uf540", 
			"gas-pump" => "\uf52f", 
			"building" => "\uf1ad", 
			"hotel" => "\uf594", 
			"road" => "\uf018", 
			"car" => "\uf1b9", 
			"shop" => "\uf54f", 
			"store" => "\uf54e", 
			"wifi" => "\uf1eb", 
			"plane" => "\uf072", 
			"bus" => "\uf207", 
			"RotateRight" => "\uf2f9", 
			"QuestionCircle" => "\uf059", 
			"Camera" => "\uf030", 
			"FolderOpen" => "\uf07c", 
			"FaceId" => "\ue2ff", 
			"Fingerprint" => "\uf577", 
			"FileLines" => "\uf15c", 
			"" => "\ue1fe", 
			_ => "\ue1fe", 
		};
	}
}
