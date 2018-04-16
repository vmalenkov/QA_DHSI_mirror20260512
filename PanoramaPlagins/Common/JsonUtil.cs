using ICSharpCode.SharpZipLib.Core;
using ICSharpCode.SharpZipLib.Zip;
using Newtonsoft.Json.Linq;
using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace PanoramaPlagins.Common
{
    public class JsonUtil
    {
        /// <summary>
        /// Extract and decrypt zip extract
        /// </summary>
        /// <param name="archiveFilenameIn"></param>
        /// <param name="password"></param>
        /// <param name="outFolder"></param>
        public static void ExtractZipFile(string archiveFilenameIn, string password, string outFolder)
        {
            ZipFile zf = null;
            try
            {
                FileStream fs = File.OpenRead(archiveFilenameIn);
                zf = new ZipFile(fs);
                if (!String.IsNullOrEmpty(password))
                {
                    zf.Password = password;     // AES encrypted entries are handled automatically
                }
                foreach (ZipEntry zipEntry in zf)
                {
                    if (!zipEntry.IsFile)
                    {
                        continue;           // Ignore directories
                    }
                    String entryFileName = zipEntry.Name;
                    // to remove the folder from the entry:- entryFileName = Path.GetFileName(entryFileName);
                    // Optionally match entrynames against a selection list here to skip as desired.
                    // The unpacked length is available in the zipEntry.Size property.

                    byte[] buffer = new byte[4096];     // 4K is optimum
                    Stream zipStream = zf.GetInputStream(zipEntry);

                    // Manipulate the output filename here as desired.
                    String fullZipToPath = Path.Combine(outFolder, entryFileName);
                    string directoryName = Path.GetDirectoryName(fullZipToPath);
                    if (directoryName.Length > 0)
                        Directory.CreateDirectory(directoryName);

                    // Unzip file in buffered chunks. This is just as fast as unpacking to a buffer the full size
                    // of the file, but does not waste memory.
                    // The "using" will close the stream even if an exception occurs.
                    using (FileStream streamWriter = File.Create(fullZipToPath))
                    {
                        StreamUtils.Copy(zipStream, streamWriter, buffer);
                    }
                }
            }
            catch (Exception ex)
            {
                throw new Exception("ExtractZipFile Exception: " + ex.Message);
            }
            finally
            {
                if (zf != null)
                {
                    zf.IsStreamOwner = true; // Makes close also shut the underlying stream
                    zf.Close(); // Ensure we release resources
                }
            }
        }

        /// <summary>
        /// Parse JASON to ???
        /// </summary>
        /// <returns></returns>
        public static JArray ParseJason(string jsonFilePath)
        {
            JArray jArray = null;
            try
            {
                //Read Jason
                string myString = "";
                using (System.IO.StreamReader myFile = new System.IO.StreamReader(jsonFilePath))
                {
                    myString = myFile.ReadToEnd();
                }
                jArray = JArray.Parse(myString);

                int index = 0;
                foreach (JToken token in jArray.Children())
                {
                    ParceJSONToken(token, index.ToString(), jArray);
                    index++;
                }
            }
            catch (Exception ex)
            {
                throw new Exception("ParseJason Exception: " + ex.Message);
            }
            return jArray;
        }

        public static JArray ParseJasonFromString(string jsonString)
        {
            JArray jArray = null;
            try
            {
                //Read Jason
                //string myString = "";
                //using (System.IO.StreamReader myFile = new System.IO.StreamReader(jsonFilePath))
                //{
                //    myString = myFile.ReadToEnd();
                //}
                jArray = JArray.Parse(jsonString);

                int index = 0;
                foreach (JToken token in jArray.Children())
                {
                    ParceJSONToken(token, index.ToString(), jArray);
                    index++;
                }
            }
            catch (Exception ex)
            {
                throw new Exception("ParseJason Exception: " + ex.Message);
            }
            return jArray;
        }

        public static List<string> GetJasonValues(JArray jArray, string jPath)
        {
            List<string> res = new List<string>();

            string[] pathList = jPath.Split('|');

            JArray targetTokens = jArray;
            for (int i = 0; i < pathList.Length; i++)
            {
                targetTokens = SearchJArray(targetTokens, pathList[i], jArray);
            }

            foreach (JToken token in targetTokens)
            {
                res.Add(token.ToString());
            }

            return res;
        }

        private static void ParceJSONToken(JToken token, string level, JArray jArray)
        {
            string tokenType = token.GetType().ToString();

            string description = "Level [" + (level) + "] Type [" + tokenType + "]";

            switch (token.Type)
            {
                case JTokenType.String:
                    string value = token.ToString();

                    description += " Value [" + value + "]";
                    Console.WriteLine(description);

                    if (value.StartsWith("#"))
                    {
                        //TODO: process reference
                        JArray tokens = SearchJToken(0, value.Replace("#", ""), jArray);
                        foreach (JToken child in tokens)
                        {
                            ParceJSONToken(child, level, jArray);
                        }
                    }
                    break;
                case JTokenType.Property:
                    JProperty jProperty = (JProperty)token;
                    description += " PropertyName [" + ((JProperty)token).Name + "]";
                    Console.WriteLine(description);
                    break;
            }

            int index = 0;
            foreach (JToken child in token.Children())
            {
                ParceJSONToken(child, level + "." + index, jArray);
                index++;
            }
        }

        private static JArray SearchJToken(int searchByInd, string refID, JArray jArray)
        {
            JArray results = new JArray();

            foreach (JToken token in jArray.Children())
            {
                if (token[searchByInd].ToString().Equals(refID))
                {
                    results.Add(token);
                }
            }

            return results;
        }

        private static JArray SearchJArray(JArray source, string key, JArray origSource)
        {
            JArray result = new JArray();

            foreach (JToken token in source)
            {
                JToken child = null;
                int keyIndex = 1;
                int index = -1;

                //Search for token in source array
                if (token.Type == JTokenType.Object)
                {
                    child = token[key];
                    if (child.Type == JTokenType.Array)
                    {
                        foreach (JToken subChild in child)
                        {
                            result.Add(subChild);
                        }
                    }
                    else { result.Add(child); }
                }
                else
                {
                    if (int.TryParse(key.Replace("#", ""), out index))
                    {
                        keyIndex = 0;
                    }

                    if (token[keyIndex].ToString().Equals(key.Replace("#", "")))
                    {
                        if (key.StartsWith("#"))
                        {
                            result.Add(token);
                            continue;
                        }

                        child = token[2];
                        if (child.Type == JTokenType.Array)
                        {
                            if (child[0].ToString().StartsWith("#"))
                            {
                                foreach (string refID in child)
                                {
                                    JArray subChildren = SearchJArray(origSource, refID, origSource);
                                    foreach (JToken subChild in subChildren)
                                    {
                                        result.Add(subChild);
                                    }
                                }
                            }
                        }
                        else
                        {
                            result.Add(child);
                        }

                    }
                }
            }

            return result;
        }
    }
}
