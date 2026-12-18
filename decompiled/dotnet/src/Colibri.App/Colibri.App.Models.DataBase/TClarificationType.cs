using SQLite;

namespace Colibri.App.Models.DataBase;

[Table("TClarificationType")]
public class TClarificationType
{
	[PrimaryKey]
	public byte ClarificationTypeId { get; set; }

	public string Description { get; set; }

	public string Detail { get; set; }

	public int IdCategory { get; set; }

	public int IdSubCategory { get; set; }

	public int IdType { get; set; }

	public int ActionTypeId { get; set; }

	public string ActionTypeDescription { get; set; }
}
