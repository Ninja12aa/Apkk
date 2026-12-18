namespace Colibri.Models.Models.Movements;

public class ClarificationType : MovementActionType
{
	public byte ClarificationTypeId { get; set; }

	public string? Description { get; set; }

	public string? Detail { get; set; }

	public int IdCategory { get; set; }

	public int IdSubCategory { get; set; }

	public int IdType { get; set; }
}
