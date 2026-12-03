package t.me.bruhstudio.bruhfuncharges.storage;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.regex.Pattern;

public final class SqlDataPaths {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private static final Pattern DATA = Pattern.compile(_str_d319d8(0, 430706893), 2);
   private static String[] _c_2f58d0 = new String[7];
   private static byte[][] _b_19e217 = new byte[7][];

   private SqlDataPaths() {
   }

   public static boolean managed(File var0) {
      return _native_api_9(var0);
   }

   static {
      _str_chunk_0();
      _sec_c6abb7();
   }

   private static void _sec_c6abb7() {
   }

   private static Pattern _f_64daa1() {
      return DATA;
   }

   private static String _str_d319d8(int var0, int var1) {
      String var2 = _c_2f58d0[var0];
      switch (var2 != null ? -1303823342 : -1536650544) {
         case -1536650544:
            byte[] var3 = _b_19e217[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -88,
               111,
               -19,
               68,
               112,
               50,
               108,
               33,
               -23,
               24,
               -51,
               -2,
               -8,
               122,
               -121,
               -94,
               31,
               -39,
               -72,
               90,
               100,
               103,
               -34,
               -79,
               100,
               -35,
               45,
               120,
               96,
               -25,
               15,
               107
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1972134586 : -2101047575) {
                  case -2101047575:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_2f58d0[var0] = var7;
                     return var7;
                  case -1972134586:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-334362397) {
                        case -334362397:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1303823342:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_19e217[0] = new byte[]{77, 64, 96, 116};
      _b_19e217[1] = new byte[]{31, -10, 22, -90, -124, -66, -100, -49, 17, -38, 59, 29, 21, -14};
      _b_19e217[2] = new byte[]{-122, 79, 95, 8, 70, 22, -118, 109, -57, 45, 110, -68, -54, 82, 53, -2, 127, -2, 31, 22, 72, 83, 106, -15};
      _b_19e217[3] = new byte[]{-36, -125, -110, -14, 71, -52, 5, -107, -64};
      _b_19e217[4] = new byte[]{-99, -18, -1, 64, 10, -66, 125};
      _b_19e217[5] = new byte[]{7, 44, 49, 43, -53};
      _b_19e217[6] = new byte[]{-121, 95, 113, -128, 95, 3};
   }

   private static boolean _native_api_9(File var0) {
      switch ((3514 * 3515 & 1) != 0 ? -1123738224 : -1604039076) {
         case -1604039076:
            Path var1 = _jvm_bridge_11(_jvm_bridge_10());
            Path var2 = var0.toPath().toAbsolutePath().normalize();

            return ((switch (var2.startsWith(var1) ? 1655662783 : -661748231) {
               case 1655662783 -> {
                  switch (_jvm_bridge_12()
                        .matcher(var1.relativize(var2).toString().replace((char)(-82031584 + 82031676), (char)(183861223 ^ 183861192)))
                        .matches()
                     ? 124639547
                     : 669778021) {
                     case 124639547:
                        yield 606402702 ^ 606402703;
                        switch (-1915266913) {
                           case -1915266913:
                           default:
                              throw null;
                        }
                     case 669778021:
                        break;
                     default:
                        throw null;
                  }
               }
               case -661748231 -> -129955627 + 129955627;
               default -> throw null;
            }) != 0);
         case -1123738224:
            throw null;
         default:
            throw null;
      }
   }

   private static SqlSettings _jvm_bridge_10() {
      return SqlStorage.settings();
   }

   private static Path _jvm_bridge_11(SqlSettings var0) {
      return var0.root();
   }

   private static Pattern _jvm_bridge_12() {
      return _f_64daa1();
   }
}
