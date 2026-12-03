package t.me.bruhstudio.bruhfuncharges.storage;

import java.nio.charset.StandardCharsets;

public final class SqlStorageException extends IllegalStateException {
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
   private static String[] _c_4e1a4a;
   private static byte[][] _b_7e7c8e;

   public SqlStorageException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public SqlStorageException(String var1) {
      super(var1);
   }

   private static void _sec_c74287() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_dab1fa(int var0, int var1) {
      String var2 = _c_4e1a4a[var0];
      switch (var2 != null ? 316494115 : -2049691662) {
         case -2049691662:
            byte[] var3 = _b_7e7c8e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               41,
               107,
               -108,
               -84,
               112,
               -41,
               46,
               82,
               77,
               88,
               -119,
               -14,
               86,
               6,
               111,
               -80,
               108,
               17,
               -127,
               -33,
               15,
               88,
               -39,
               -97,
               53,
               -102,
               118,
               123,
               38,
               101,
               36,
               -7
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -800562245 : -1926118924) {
                  case -1926118924:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4e1a4a[var0] = var7;
                     return var7;
                  case -800562245:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (920008043) {
                        case 920008043:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 316494115:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_7e7c8e[0] = new byte[]{15, 78, -31, -20, 21, -25, 80, 30, 36, 38, -15, -77, 42, 50};
      _b_7e7c8e[1] = new byte[]{-126, -102, -57, 126, -61, 34, 41, -128, -26, -68, -53, 46, -31, -1, 60, 114, -119, -25, -57, 13, -90, -67, -116, 65};
      _b_7e7c8e[2] = new byte[]{-116, 0, 102, -64, -106, -82, -54, 60, -75};
      _b_7e7c8e[3] = new byte[]{10, 74, 72, 54, 28, -5, -15};
      _b_7e7c8e[4] = new byte[]{-87, 65, 58, -112, -28};
      _b_7e7c8e[5] = new byte[]{80, 71, -27, -10, 9, -6};
   }

   private static void _native_clinit_5() {
      _c_4e1a4a = new String[6];
      _b_7e7c8e = new byte[6][];
      _str_chunk_0();
      _sec_c74287();
   }
}
