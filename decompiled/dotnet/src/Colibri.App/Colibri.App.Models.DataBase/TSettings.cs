using System;
using System.Collections.Generic;
using System.Linq;
using Microsoft.Maui.ApplicationModel;
using SQLite;

namespace Colibri.App.Models.DataBase;

[Table("TSettings")]
public class TSettings
{
	public const string NextDateToUpdate = "NextDateToUpdate";

	public const string CurrentAppVersionKey = "CurrentAppVersionKey";

	public const string LastUpdateTypeOfClarifications = "LastUpdateTypeOfClarifications";

	[PrimaryKey]
	public string Key { get; set; }

	public string Value { get; set; }

	public bool Active { get; set; }

	public static IEnumerable<TSettings> ConvertToTableDB()
	{
		List<TSettings> list = new List<TSettings>();
		Dictionary<string, string> defaults = GetDefaults();
		if (defaults.Count > 0)
		{
			list.AddRange(defaults.Select((KeyValuePair<string, string> s) => new TSettings
			{
				Key = s.Key,
				Value = s.Value
			}));
		}
		return list;
	}

	private static Dictionary<string, string> GetDefaults()
	{
		return new Dictionary<string, string>
		{
			{
				"NextDateToUpdate",
				DateTime.Now.ToString()
			},
			{
				"CurrentAppVersionKey",
				AppInfo.Current.VersionString
			},
			{
				"LastUpdateTypeOfClarifications",
				string.Empty
			}
		};
	}
}
