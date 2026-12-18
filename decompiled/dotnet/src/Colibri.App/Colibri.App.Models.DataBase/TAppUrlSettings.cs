using SQLite;

namespace Colibri.App.Models.DataBase;

[Table("TAppUrlSettings")]
public class TAppUrlSettings
{
	public const string NextDateToUpdate = "NextDateToUpdate";

	[PrimaryKey]
	public string Key { get; set; }

	public string Value { get; set; }
}
