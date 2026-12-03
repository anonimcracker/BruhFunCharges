package t.me.bruhstudio.bruhfuncharges.db;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfuncharges.api.ChargeBurn;
import t.me.bruhstudio.bruhfuncharges.api.ChargeEntry;
import t.me.bruhstudio.bruhfuncharges.api.ChargesApi;
import t.me.bruhstudio.bruhfuncharges.config.Settings;
import t.me.bruhstudio.bruhfuncharges.storage.SqlStorage;

public final class ChargesService implements ChargesApi, AutoCloseable {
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
   final ChargesServiceSql chargesServiceSql = new ChargesServiceSql(this);
   final ChargesServiceBalances chargesServiceBalances = new ChargesServiceBalances(this);
   final ChargesServiceHistory chargesServiceHistory = new ChargesServiceHistory(this);
   final ChargesServiceExpiry chargesServiceExpiry = new ChargesServiceExpiry(this);
   static final long CACHE_MILLIS = 2000L;
   final JavaPlugin plugin;
   final Settings settings;
   final Connection db;
   final Map<UUID, ChargesService.Cached> cache = new HashMap<>();
   Collection<String> counted = List.of();
   ChargesService.Listener changed = _lambda_bridge_24();
   private static String[] _c_ee4cf0;
   private static byte[][] _b_cd2526;

   public ChargesService(JavaPlugin var1, Settings var2) throws SQLException {
      this.plugin = var1;
      this.settings = var2;
      File var3 = new File(var1.getDataFolder(), var2.databaseFile());
      String var7 = var3.getAbsolutePath();
      this.db = SqlStorage.openUrl(
         new String(
               new char[]{
                  (char)('錏' ^ '鍥'),
                  (char)('餵' ^ '饑'),
                  (char)('ꐟ' ^ 'ꑽ'),
                  (char)('讇' ^ '诤'),
                  (char)(29135 ^ 29173),
                  (char)('\ue3f8' ^ '\ue38b'),
                  (char)(31918 ^ 31967),
                  (char)(19613 ^ 19697),
                  (char)(26474 ^ 26371),
                  (char)(17147 ^ 17039),
                  (char)(25718 ^ 25619),
                  (char)(7137 ^ 7131)
               }
            )
            + var7
      );

      try (Statement var4 = this.db.createStatement()) {
         var4.execute(_str_106e57(0, 1056497115));
         var4.execute(_str_106e57(1, -1597008423));
         var4.execute(_str_106e57(2, 43475893));
         var4.execute(_str_106e57(3, -463545313));
         var4.execute(_str_106e57(4, 1176913012));
         var4.execute(_str_106e57(5, 703427554));
         var4.execute(_str_106e57(6, -1951051443));
      }
   }

   @Nullable
   public synchronized String meta(String var1) {
      return this._native_api_34(var1);
   }

   public synchronized void setMeta(String var1, String var2) {
      this._native_api_35(var1, var2);
   }

   public void onChange(ChargesService.Listener var1) {
      this._native_api_36(var1);
   }

   @Override
   public synchronized long balance(UUID var1) {
      return this._native_api_37(var1);
   }

   @Override
   public boolean canAfford(UUID var1, long var2) {
      return this._native_api_38(var1, var2);
   }

   @Override
   public void give(UUID var1, long var2, String var4) {
      this._native_api_39(var1, var2, var4);
   }

   @Override
   public synchronized void give(UUID var1, long var2, String var4, long var5) {
      this._native_api_40(var1, var2, var4, var5);
   }

   @Override
   public synchronized boolean take(UUID var1, long var2, String var4) {
      return this._native_api_41(var1, var2, var4);
   }

   public synchronized boolean spend(UUID var1, long var2, String var4, String var5) {
      return this._native_api_42(var1, var2, var4, var5);
   }

   @Override
   public synchronized void set(UUID var1, long var2) {
      this._native_api_43(var1, var2);
   }

   @Override
   public synchronized void close() {
      this._native_api_44();
   }

   @Override
   public List<ChargeEntry> history(UUID var1, int var2) {
      return this._native_api_45(var1, var2);
   }

   @Override
   public List<ChargeBurn> upcomingBurns(UUID var1, int var2) {
      return this._native_api_46(var1, var2);
   }

   @Override
   public ChargeBurn nextExpiry(UUID var1) {
      return this._native_api_47(var1);
   }

   @Override
   public int purchased(UUID var1, String var2) {
      return this._native_api_48(var1, var2);
   }

   @Override
   public int purchasedTotal(UUID var1) {
      return this._native_api_49(var1);
   }

   public void countedProducts(Collection<String> var1) {
      this._native_api_50(var1);
   }

   public Map<String, Integer> purchases(UUID var1) {
      return this._native_api_51(var1);
   }

   public void recordPurchase(UUID var1, String var2) {
      this._native_api_52(var1, var2);
   }

   @Override
   public void resetPurchases(UUID var1) {
      this._native_api_53(var1);
   }

   public List<ChargesService.Burned> burnExpired() {
      return this._native_api_54();
   }

   private static ChargesService.Listener _lambda_bridge_24() {
      return _jvm_bridge_57();
   }

   private static ChargesService.Reader _lambda_bridge_25() {
      return _jvm_bridge_58();
   }

   private static void _sec_7bac81() {
   }

   static {
      _native_clinit_59();
   }

   private static String _str_106e57(int var0, int var1) {
      String var2 = _c_ee4cf0[var0];
      switch (var2 != null ? -102349879 : -101372230) {
         case -102349879:
            return var2;
         case -101372230:
            byte[] var3 = _b_cd2526[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               79,
               66,
               -82,
               33,
               -24,
               -92,
               70,
               -63,
               -52,
               -92,
               -96,
               -67,
               -80,
               116,
               -121,
               -47,
               -8,
               -59,
               117,
               47,
               -114,
               -38,
               21,
               105,
               85,
               101,
               -52,
               -63,
               74,
               -84,
               52,
               58
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2079685003 : -807356646) {
                  case -2079685003:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1000911519) {
                        case -1000911519:
                           continue;
                        default:
                           throw null;
                     }
                  case -807356646:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ee4cf0[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_cd2526[0] = new byte[]{
         -41,
         -51,
         19,
         94,
         103,
         60,
         -98,
         -85,
         86,
         59,
         20,
         -58,
         75,
         -32,
         57,
         -49,
         109,
         87,
         -39,
         49,
         16,
         95,
         -92,
         4,
         -38,
         -21,
         20,
         -99,
         -16,
         5,
         -81,
         108,
         -15,
         -20,
         126,
         118,
         87,
         89,
         -9,
         -79,
         67,
         60,
         31,
         -58,
         57,
         -119,
         47,
         -67,
         106,
         85,
         -52,
         67,
         12,
         39,
         -90,
         18,
         -41,
         -104,
         117,
         -86,
         -59,
         62,
         -123,
         74,
         -41,
         -51,
         19,
         82,
         118,
         55,
         -22,
         -45,
         55,
         12,
         45,
         -22,
         15,
         -119,
         43,
         -86,
         123,
         76,
         -83,
         95,
         26,
         83,
         -51,
         25,
         -37,
         -12,
         120,
         -45,
         -79,
         16,
         -95,
         107,
         -31,
         -15,
         34,
         63,
         122,
         55,
         -22,
         -70,
         80,
         60,
         10,
         -93,
         37,
         -26,
         43,
         -49,
         109,
         77,
         -63,
         93,
         121,
         39,
         -120,
         47,
         -2,
         -47,
         70,
         -102,
         -30,
         46,
         -83,
         112,
         -76,
         -42,
         24,
         75,
         118,
         62,
         -5,
         -83,
         55,
         55,
         23,
         -41,
         75,
         -25,
         42,
         -93,
         111,
         52,
         -83,
         98,
         58,
         114,
         -97,
         52,
         -21,
         -104,
         96,
         -70,
         -55,
         37,
         -20,
         74,
         -37,
         -53,
         118,
         81,
         102,
         53,
         -14,
         -45,
         55,
         26,
         42,
         -26,
         10,
         -35,
         26,
         -117,
         124,
         121,
         -7,
         49,
         28,
         73,
         -71,
         18,
         -55,
         -3,
         102,
         -33,
         -33,
         62,
         -104,
         36,
         -38,
         -54,
         26,
         83,
         26
      };
      _b_cd2526[1] = new byte[]{
         -43,
         -123,
         36,
         -64,
         101,
         116,
         -87,
         40,
         91,
         117,
         42,
         69,
         73,
         -88,
         14,
         81,
         111,
         31,
         -18,
         -81,
         18,
         23,
         -109,
         -102,
         -40,
         -93,
         35,
         8,
         -9,
         65,
         -92,
         -8,
         -9,
         -93,
         2,
         -23,
         84,
         66,
         -42,
         20,
         96,
         88,
         11,
         61,
         38,
         -81,
         104,
         19,
         64,
         36,
         -39,
         -25,
         50,
         60,
         -14,
         -68,
         -7,
         -103,
         103,
         72
      };
   }

   private static void _str_chunk_1() {
      _b_cd2526[2] = new byte[]{
         -71,
         115,
         124,
         98,
         9,
         -126,
         -15,
         -118,
         55,
         -125,
         114,
         -25,
         37,
         94,
         86,
         -13,
         3,
         -23,
         -74,
         13,
         126,
         -31,
         -53,
         56,
         -76,
         85,
         123,
         -86,
         -101,
         -73,
         -4,
         90,
         -101,
         85,
         90,
         75,
         56,
         -76,
         -114,
         -90,
         1,
         -73,
         94,
         -51,
         96,
         100,
         48,
         -100,
         3,
         -122,
         -128,
         76,
         79,
         -38,
         -22,
         14,
         -109,
         46,
         62,
         -69,
         -113,
         -90,
         -47,
         93,
         -119,
         126,
         88,
         87,
         116
      };
      _b_cd2526[3] = new byte[]{
         19,
         -52,
         -75,
         -124,
         -93,
         61,
         56,
         113,
         -110,
         58,
         -78,
         28,
         -113,
         -31,
         -97,
         21,
         -87,
         86,
         127,
         -21,
         -44,
         94,
         2,
         -34,
         30,
         -22,
         -78,
         77,
         60,
         3,
         30,
         -79,
         34,
         -25,
         -40,
         -84,
         -109,
         88,
         81,
         107,
         -121,
         61,
         -71,
         28,
         -3,
         -120,
         -119,
         103,
         -82,
         84,
         106,
         -103,
         -56,
         38,
         0,
         -56,
         19,
         -103,
         -45,
         112,
         1,
         63,
         35,
         -112,
         19,
         -52,
         -75,
         -120,
         -78,
         54,
         76,
         9,
         -13,
         13,
         -117,
         48,
         -53,
         -120,
         -115,
         112,
         -65,
         77,
         11,
         -123,
         -34,
         82,
         107,
         -61,
         31,
         -11,
         -34,
         9,
         117,
         4,
         25,
         -2,
         25,
         -48,
         -92,
         -128,
         -80,
         61,
         74,
         5,
         -99,
         55,
         -86,
         121,
         -31,
         -3,
         -107,
         121,
         -53,
         57,
         79,
         -82,
         -3,
         114,
         42,
         -83,
         3,
         -9,
         -58,
         96,
         18,
         53,
         56,
         -2,
         30,
         -47,
         -92,
         -27,
         -71,
         45,
         84,
         105,
         -1,
         88,
         -107,
         48,
         -63,
         -52,
         -7,
         97,
         -94,
         65,
         127,
         -21,
         -33,
         73,
         31,
         -83,
         4,
         -20,
         -34,
         105,
         121,
         80,
         25,
         -79,
         37,
         -20,
         -109,
         -96,
         -41,
         44,
         93,
         125,
         -121,
         88,
         -80,
         22,
         -5,
         -120,
         -105,
         96,
         -85,
         85,
         7,
         -21,
         -13,
         103,
         39,
         -20,
         36,
         -38,
         -9,
         5,
         28,
         62,
         62,
         -101,
         23,
         -37,
         -94,
         -27,
         -71,
         55,
         76,
         5,
         -99,
         45,
         -78,
         21,
         -122
      };
   }

   private static void _str_chunk_2() {
      _b_cd2526[4] = new byte[]{
         120,
         84,
         -51,
         38,
         -56,
         -91,
         64,
         -50,
         -10,
         -92,
         -61,
         -93,
         -28,
         121,
         -25,
         -73,
         -62,
         -50,
         7,
         73,
         -65,
         -58,
         122,
         124,
         117,
         114,
         -54,
         -18,
         90,
         -112,
         77,
         20,
         82,
         117,
         -4,
         8,
         -18,
         -103,
         63,
         -14,
         -51,
         -119,
         -30,
         -37,
         -117,
         126,
         -127,
         -1,
         -27,
         -14,
         39,
         6,
         -120,
         -25,
         27,
         90,
         84,
         72,
         -114,
         -85,
         30,
         -127,
         118,
         85
      };
      _b_cd2526[5] = new byte[]{
         -18,
         99,
         6,
         73,
         94,
         -110,
         -117,
         -68,
         111,
         -107,
         1,
         -47,
         114,
         78,
         44,
         -40,
         84,
         -7,
         -52,
         38,
         41,
         -15,
         -79,
         19,
         -29,
         69,
         1,
         -104,
         -35,
         -83,
         -70,
         123,
         -52,
         66,
         38,
         123,
         34,
         -94,
         -34,
         -127,
         74,
         -9,
         25,
         -47,
         10,
         83,
         74,
         -74,
         85,
         -30,
         -72,
         72,
         57,
         -27,
         -76,
         108,
         -105,
         102,
         83,
         -121,
         -52,
         -86,
         -70,
         103,
         -115,
         101,
         6,
         80,
         94,
         -9,
         -27,
         -89,
         122,
         -9,
         3,
         -63,
         30,
         75,
         70,
         -40,
         121,
         -39,
         -19,
         104,
         24,
         -119,
         -79,
         14,
         -29,
         83,
         102,
         -83,
         -6,
         -1,
         -105,
         92,
         -7,
         17,
         13,
         93,
         70,
         -101,
         -121,
         -56,
         126,
         -123,
         4,
         -39,
         19,
         85,
         51,
         -40,
         81,
         -13,
         -63,
         46,
         25,
         -36,
         -111,
         36,
         -101,
         54,
         81,
         -102,
         -57,
         -69,
         -84,
         112,
         -39,
         24,
         106
      };
      _b_cd2526[6] = new byte[]{
         65,
         65,
         94,
         -21,
         -15,
         -80,
         -45,
         30,
         -64,
         -73,
         89,
         115,
         -35,
         108,
         116,
         122,
         -5,
         -37,
         -108,
         -124,
         -122,
         -45,
         -23,
         -79,
         76,
         103,
         89,
         39,
         98,
         -119,
         -32,
         -103,
         105,
         51,
         79,
         -17,
         -3,
         -95,
         -45,
         26,
         -45,
         -68,
         88,
         119,
         -81,
         124,
         18,
         17,
         -16,
         -51,
         -20,
         -124,
         -75,
         -85,
         -12,
         -89,
         64,
         96,
         89,
         4,
         72,
         -87,
         -95,
         -1,
         87,
         95,
         87,
         -125
      };
   }

   private static void _str_chunk_3() {
      _b_cd2526[7] = new byte[]{
         -42,
         -58,
         -127,
         9,
         106,
         58,
         26,
         -27,
         82,
         58,
         -109,
         -16,
         13,
         -37,
         -113,
         -35,
         0,
         100,
         37,
         98,
         40,
         57,
         73,
         82,
         -60,
         -29,
         -27,
         -23,
         -55,
         78,
         119,
         123,
         -96,
         -95,
         -14,
         3,
         118,
         78,
         121,
         -29,
         82,
         40,
         -112,
         -103,
         35,
         -22,
         -45,
         -41,
         1,
         47,
         77,
         13,
         126,
         69,
         57,
         64,
         -60,
         -5,
         -11,
         -116,
         -55,
         35,
         28,
         119,
         -23,
         -75,
         -73,
         52,
         91,
         2,
         79,
         -56,
         121,
         10,
         -14,
         -90
      };
      _b_cd2526[8] = new byte[]{-114, 97, -115, -117, 106, -110, 110, 103, 66, -36, -114, 22, 43, 70};
      _b_cd2526[9] = new byte[]{126, -14, -47, -7, -63, 16, 109, 25, -3, 1, -50, 107, -99, -52, -8, 25, -121, 114, 31, -9, -67, 126, 108, -67};
      _b_cd2526[10] = new byte[]{-31, 91, 15, 68, 5, -81, -15, -90, 63};
      _b_cd2526[11] = new byte[]{6, -11, 80, -74, -18, 30, -69};
      _b_cd2526[12] = new byte[]{16, -48, -84, 20, -93};
      _b_cd2526[13] = new byte[]{49, 108, -13, 127, -106, -117};
   }

   private String _native_api_34(String var1) {
      switch ((4917 * 4918 & 1) != 0 ? 2136241284 : 1051380097) {
         case 1051380097:
            ChargesServiceSql var10000 = this.chargesServiceSql;
            String var10001 = new String(
               new char[]{
                  (char)('뀴' ^ '끧'),
                  (char)('肝' ^ '胘'),
                  (char)('魤' ^ '鬨'),
                  (char)('鵺' ^ '鴿'),
                  (char)(13583 ^ 13644),
                  (char)(19460 ^ 19536),
                  (char)('톃' ^ '톣'),
                  (char)('힛' ^ 'ퟭ'),
                  (char)('\ue918' ^ '\ue938'),
                  (char)('먼' ^ '멺'),
                  (char)('飙' ^ '颋'),
                  (char)('\uaa37' ^ '꩸'),
                  (char)('\ued24' ^ '\ued69'),
                  (char)(31516 ^ 31548),
                  (char)('ꌗ' ^ 'ꍺ'),
                  (char)('\ud95d' ^ '\ud938'),
                  (char)('씼' ^ '안'),
                  (char)('鳇' ^ '鲦'),
                  (char)('칉' ^ '칩'),
                  (char)(15698 ^ 15621),
                  (char)('ꙧ' ^ '\ua62f'),
                  (char)('\uda4b' ^ '\uda0e'),
                  (char)('뚋' ^ '뛙'),
                  (char)(17596 ^ 17657),
                  (char)(8030 ^ 8062),
                  (char)('险' ^ '阂'),
                  (char)(30395 ^ 30342),
                  (char)(18412 ^ 18387)
               }
            );
            ChargesService.Reader var10002 = _jvm_bridge_60();
            Object[] var10004 = new Object[-185555862 + 185555863];
            var10004[-125033383 + 125033383] = var1;
            return (String)_jvm_bridge_61(var10000, var10001, var10002, null, var10004);
         case 2136241284:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_35(String var1, String var2) {
      switch ((1955 * 1956 & 1) != 0 ? 547407763 : 447399755) {
         case 447399755:
            ChargesServiceSql var10000 = this.chargesServiceSql;
            String var10001 = _str_106e57(7, 1836894928);
            Object[] var10002 = new Object[(170571143 ^ -170571141) + ((170571143 & -170571141) << 1)];
            var10002[-108038216 + 108038216] = var1;
            var10002[(127402583 ^ -127402582) + ((127402583 & -127402582) << 1)] = var2;
            _jvm_bridge_62(var10000, var10001, var10002);
            return;
         case 547407763:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_36(ChargesService.Listener var1) {
      switch ((8374 * 8375 & 1) != 0 ? 629040297 : -1152775467) {
         case -1152775467:
            this.changed = var1;
            return;
         case 629040297:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_37(UUID var1) {
      switch ((7248 * 7249 & 1) != 0 ? 696351765 : -1906404367) {
         case -1906404367:
            return _jvm_bridge_63(this.chargesServiceBalances, var1);
         case 696351765:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_38(UUID var1, long var2) {
      switch ((8712 * 8713 & 1) != 0 ? -112744617 : 463005669) {
         case -112744617:
            throw null;
         case 463005669:
            return _jvm_bridge_64(this.chargesServiceBalances, var1, var2);
         default:
            throw null;
      }
   }

   private void _native_api_39(UUID var1, long var2, String var4) {
      switch ((256 * 257 & 1) != 0 ? 248691726 : -978275102) {
         case -978275102:
            _jvm_bridge_65(this.chargesServiceBalances, var1, var2, var4);
            return;
         case 248691726:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_40(UUID var1, long var2, String var4, long var5) {
      switch ((9714 * 9715 & 1) != 0 ? -1055889770 : -1716794552) {
         case -1716794552:
            _jvm_bridge_66(this.chargesServiceBalances, var1, var2, var4, var5);
            return;
         case -1055889770:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_41(UUID var1, long var2, String var4) {
      switch ((9911 * 9912 & 1) != 0 ? -293934415 : 1294429812) {
         case -293934415:
            throw null;
         case 1294429812:
            return _jvm_bridge_67(this.chargesServiceBalances, var1, var2, var4);
         default:
            throw null;
      }
   }

   private boolean _native_api_42(UUID var1, long var2, String var4, String var5) {
      switch ((2492 * 2493 & 1) != 0 ? 1989091644 : -318654466) {
         case -318654466:
            return _jvm_bridge_68(this.chargesServiceBalances, var1, var2, var4, var5);
         case 1989091644:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_43(UUID var1, long var2) {
      switch ((4044 * 4045 & 1) != 0 ? 701648898 : -347659695) {
         case -347659695:
            _jvm_bridge_69(this.chargesServiceBalances, var1, var2);
            return;
         case 701648898:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_44() {
      if ((8262 * 8263 & 1) != 0) {
         throw null;
      } else {
         try {
            this.db.close();
         } catch (SQLException var3) {
            Logger var10000 = this.plugin.getLogger();
            String var2 = var3.getMessage();
            var10000.warning(
               new String(
                     new char[]{
                        (char)('\ue25b' ^ '\ue666'),
                        (char)('醱' ^ '閄'),
                        (char)('녷' ^ '녗'),
                        (char)(19020 ^ 19983),
                        (char)('膮' ^ '薚'),
                        (char)(19339 ^ 20411),
                        (char)(4857 ^ 5826),
                        (char)(28225 ^ 27263),
                        (char)(23700 ^ 22741),
                        (char)(10146 ^ 9198),
                        (char)('뤸' ^ '뤘'),
                        (char)('춆' ^ '즱'),
                        (char)('콫' ^ '쭛'),
                        (char)(26116 ^ 25150),
                        (char)(31015 ^ 32103),
                        (char)(7209 ^ 6242),
                        (char)('폋' ^ '힉'),
                        (char)(32511 ^ 31411),
                        (char)(12228 ^ 12260),
                        (char)('보' ^ '룅'),
                        (char)('ꊒ' ^ 'ꚢ'),
                        (char)(24366 ^ 23321),
                        (char)('鉫' ^ '阨'),
                        (char)('큚' ^ '큠'),
                        (char)('랐' ^ '랰')
                     }
                  )
                  + var2
            );
         }
      }
   }

   private List<ChargeEntry> _native_api_45(UUID var1, int var2) {
      switch ((287 * 288 & 1) != 0 ? 1504342911 : 1350614512) {
         case 1350614512:
            return _jvm_bridge_70(this.chargesServiceHistory, var1, var2);
         case 1504342911:
            throw null;
         default:
            throw null;
      }
   }

   private List<ChargeBurn> _native_api_46(UUID var1, int var2) {
      switch ((2836 * 2837 & 1) != 0 ? 911529085 : 850960289) {
         case 850960289:
            return _jvm_bridge_71(this.chargesServiceHistory, var1, var2);
         case 911529085:
            throw null;
         default:
            throw null;
      }
   }

   private ChargeBurn _native_api_47(UUID var1) {
      switch ((624 * 625 & 1) != 0 ? 1385558438 : -62498180) {
         case -62498180:
            return _jvm_bridge_72(this.chargesServiceHistory, var1);
         case 1385558438:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_48(UUID var1, String var2) {
      switch ((2727 * 2728 & 1) != 0 ? -1825883390 : 1170704159) {
         case -1825883390:
            throw null;
         case 1170704159:
            return _jvm_bridge_73(this.chargesServiceHistory, var1, var2);
         default:
            throw null;
      }
   }

   private int _native_api_49(UUID var1) {
      switch ((2895 * 2896 & 1) != 0 ? 2060085387 : -1557291452) {
         case -1557291452:
            return _jvm_bridge_74(this.chargesServiceHistory, var1);
         case 2060085387:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_50(Collection<String> var1) {
      switch ((3925 * 3926 & 1) != 0 ? 2098274494 : 204096707) {
         case 204096707:
            _jvm_bridge_75(this.chargesServiceHistory, var1);
            return;
         case 2098274494:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Integer> _native_api_51(UUID var1) {
      switch ((7920 * 7921 & 1) != 0 ? 305423696 : -269724327) {
         case -269724327:
            return _jvm_bridge_76(this.chargesServiceHistory, var1);
         case 305423696:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_52(UUID var1, String var2) {
      switch ((7614 * 7615 & 1) != 0 ? 29613309 : 279754751) {
         case 29613309:
            throw null;
         case 279754751:
            _jvm_bridge_77(this.chargesServiceHistory, var1, var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_53(UUID var1) {
      switch ((2960 * 2961 & 1) != 0 ? -1253031511 : -87739425) {
         case -1253031511:
            throw null;
         case -87739425:
            _jvm_bridge_78(this.chargesServiceHistory, var1);
            return;
         default:
            throw null;
      }
   }

   private List<ChargesService.Burned> _native_api_54() {
      switch ((1783 * 1784 & 1) != 0 ? -772774907 : 1985732486) {
         case -772774907:
            throw null;
         case 1985732486:
            return _jvm_bridge_79(this.chargesServiceExpiry);
         default:
            throw null;
      }
   }

   private static String _native_api_55(ResultSet var0) {
      switch ((3912 * 3913 & 1) != 0 ? -442938044 : -1628584756) {
         case -1628584756:
            return var0.getString(-859266879 ^ -859266880);
         case -442938044:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_56(UUID var0, long var1, String var3, String var4) {
   }

   private static ChargesService.Listener _jvm_bridge_57() {
      return (var0, var1, var3, var4) -> _native_api_56(var0, var1, var3, var4);
   }

   private static ChargesService.Reader _jvm_bridge_58() {
      return var0 -> _native_api_55(var0);
   }

   private static void _native_clinit_59() {
      _c_ee4cf0 = new String[14];
      _b_cd2526 = new byte[14][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _sec_7bac81();
   }

   private static ChargesService.Reader _jvm_bridge_60() {
      return _lambda_bridge_25();
   }

   private static Object _jvm_bridge_61(ChargesServiceSql var0, String var1, ChargesService.Reader var2, Object var3, Object[] var4) {
      return var0.query(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_62(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static long _jvm_bridge_63(ChargesServiceBalances var0, UUID var1) {
      return var0.balance(var1);
   }

   private static boolean _jvm_bridge_64(ChargesServiceBalances var0, UUID var1, long var2) {
      return var0.canAfford(var1, var2);
   }

   private static void _jvm_bridge_65(ChargesServiceBalances var0, UUID var1, long var2, String var4) {
      var0.give(var1, var2, var4);
   }

   private static void _jvm_bridge_66(ChargesServiceBalances var0, UUID var1, long var2, String var4, long var5) {
      var0.give(var1, var2, var4, var5);
   }

   private static boolean _jvm_bridge_67(ChargesServiceBalances var0, UUID var1, long var2, String var4) {
      return var0.take(var1, var2, var4);
   }

   private static boolean _jvm_bridge_68(ChargesServiceBalances var0, UUID var1, long var2, String var4, String var5) {
      return var0.spend(var1, var2, var4, var5);
   }

   private static void _jvm_bridge_69(ChargesServiceBalances var0, UUID var1, long var2) {
      var0.set(var1, var2);
   }

   private static List _jvm_bridge_70(ChargesServiceHistory var0, UUID var1, int var2) {
      return var0.history(var1, var2);
   }

   private static List _jvm_bridge_71(ChargesServiceHistory var0, UUID var1, int var2) {
      return var0.upcomingBurns(var1, var2);
   }

   private static ChargeBurn _jvm_bridge_72(ChargesServiceHistory var0, UUID var1) {
      return var0.nextExpiry(var1);
   }

   private static int _jvm_bridge_73(ChargesServiceHistory var0, UUID var1, String var2) {
      return var0.purchased(var1, var2);
   }

   private static int _jvm_bridge_74(ChargesServiceHistory var0, UUID var1) {
      return var0.purchasedTotal(var1);
   }

   private static void _jvm_bridge_75(ChargesServiceHistory var0, Collection var1) {
      var0.countedProducts(var1);
   }

   private static Map _jvm_bridge_76(ChargesServiceHistory var0, UUID var1) {
      return var0.purchases(var1);
   }

   private static void _jvm_bridge_77(ChargesServiceHistory var0, UUID var1, String var2) {
      var0.recordPurchase(var1, var2);
   }

   private static void _jvm_bridge_78(ChargesServiceHistory var0, UUID var1) {
      var0.resetPurchases(var1);
   }

   private static List _jvm_bridge_79(ChargesServiceExpiry var0) {
      return var0.burnExpired();
   }

   public static record Burned(UUID player, long amount) {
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
      private static String[] _c_fd546d;
      private static byte[][] _b_738123;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public UUID player() {
         return this._native_api_13();
      }

      public long amount() {
         return this._native_api_14();
      }

      private static void _sec_cdfb6f() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_485264(int var0, int var1) {
         String var2 = _c_fd546d[var0];
         switch (var2 != null ? -180400255 : 2146315744) {
            case -180400255:
               return var2;
            case 2146315744:
               byte[] var3 = _b_738123[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  95,
                  -9,
                  -119,
                  -82,
                  1,
                  11,
                  -72,
                  -86,
                  0,
                  -53,
                  89,
                  -59,
                  73,
                  101,
                  20,
                  -70,
                  4,
                  -125,
                  114,
                  88,
                  -91,
                  98,
                  -23,
                  68,
                  -103,
                  -128,
                  120,
                  30,
                  88,
                  -20,
                  102,
                  30
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1471935890 : 682218743) {
                     case -1471935890:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-476962883) {
                           case -476962883:
                              continue;
                           default:
                              throw null;
                        }
                     case 682218743:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_fd546d[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_738123[0] = new byte[]{-124, 22, -1, -92, -103, -1, -59, -84, -108, 113, 34, -50, -56, -107};
         _b_738123[1] = new byte[]{41, 24, -43, 54, 111, -32, -80, 50, 118, 49, 20, 83, 35, -126, 72, 50, 60, 107, 59, -64, -47, -103, -77, -48};
         _b_738123[2] = new byte[]{-21, 51, -123, -120, -10, -35, -94, -114, -23};
         _b_738123[3] = new byte[]{-85, 50, 91, 126, -70, -61, 105};
         _b_738123[4] = new byte[]{-26, -11, 39, -40, -84};
         _b_738123[5] = new byte[]{84, 74, -8, -66, 10, -73};
      }

      private String _native_api_10() {
         switch ((1030 * 1031 & 1) != 0 ? 1980506618 : 1984306587) {
            case 1980506618:
               throw null;
            case 1984306587:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((3774 * 3775 & 1) != 0 ? -433248392 : 2128057471) {
            case -433248392:
               throw null;
            case 2128057471:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((8140 * 8141 & 1) != 0 ? -581507078 : -433142775) {
            case -581507078:
               throw null;
            case -433142775:
               return _jvm_bridge_18(this, var1);
            default:
               throw null;
         }
      }

      private UUID _native_api_13() {
         switch ((2312 * 2313 & 1) != 0 ? 1811293939 : -1948224776) {
            case -1948224776:
               return this.player;
            case 1811293939:
               throw null;
            default:
               throw null;
         }
      }

      private long _native_api_14() {
         switch ((3726 * 3727 & 1) != 0 ? -1361393704 : -490627567) {
            case -1361393704:
               throw null;
            case -490627567:
               return this.amount;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_fd546d = new String[6];
         _b_738123 = new byte[6][];
         _str_chunk_0();
         _sec_cdfb6f();
      }

      private static String _jvm_bridge_16(ChargesService.Burned var0) {
         return ("ChargesService.Burned[player=" + (var0).player() + ", amount=" + (var0).amount() + "]");
      }

      private static int _jvm_bridge_17(ChargesService.Burned var0) {
         return java.util.Objects.hash((var0).player(), (var0).amount());
      }

      private static boolean _jvm_bridge_18(ChargesService.Burned var0, Object var1) {
         return ((var1) instanceof ChargesService.Burned _o && java.util.Objects.equals((var0).player(), _o.player()) && java.util.Objects.equals((var0).amount(), _o.amount()));
      }
   }

   static record Cached(long value, long at) {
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
      private static String[] _c_e3f268;
      private static byte[][] _b_bef058;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public long value() {
         return this._native_api_13();
      }

      public long at() {
         return this._native_api_14();
      }

      private static void _sec_74dc() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_2350bd(int var0, int var1) {
         String var2 = _c_e3f268[var0];
         switch (var2 != null ? 1988892691 : 1432153) {
            case 1432153:
               byte[] var3 = _b_bef058[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -19,
                  -100,
                  116,
                  -110,
                  -15,
                  98,
                  -104,
                  73,
                  89,
                  108,
                  -27,
                  109,
                  -74,
                  -58,
                  -18,
                  112,
                  -103,
                  66,
                  -124,
                  -34,
                  70,
                  -106,
                  127,
                  -77,
                  -51,
                  -7,
                  -80,
                  74,
                  113,
                  -110,
                  -31,
                  110
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1185434158 : 370859288) {
                     case -1185434158:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1044283052) {
                           case -1044283052:
                              continue;
                           default:
                              throw null;
                        }
                     case 370859288:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_e3f268[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1988892691:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_bef058[0] = new byte[]{4, -64, 43, -114, 91, 43, -52, 89, -1, 107, -73, 112, 5, -117};
         _b_bef058[1] = new byte[]{-118, -88, 0, 28, -114, 82, -72, -57, 62, 77, -128, -19, -51, -6, -102, -18, -80, 113, -27, 80, 35, -74, 13, 49};
         _b_bef058[2] = new byte[]{95, 69, 95, -94, 0, -87, -91, 123, -74};
         _b_bef058[3] = new byte[]{6, 51, -127, 84, 85, -64, 110};
         _b_bef058[4] = new byte[]{126, 120, -4, -14, 118};
         _b_bef058[5] = new byte[]{-98, 66, 34, -108, -126, -67};
      }

      private String _native_api_10() {
         switch ((1276 * 1277 & 1) != 0 ? -1426467397 : -787343681) {
            case -1426467397:
               throw null;
            case -787343681:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((5540 * 5541 & 1) != 0 ? -2090111856 : -1940996564) {
            case -2090111856:
               throw null;
            case -1940996564:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((552 * 553 & 1) != 0 ? -315366781 : 439431053) {
            case -315366781:
               throw null;
            case 439431053:
               return _jvm_bridge_18(this, var1);
            default:
               throw null;
         }
      }

      private long _native_api_13() {
         switch ((6162 * 6163 & 1) != 0 ? -464543313 : 1530585919) {
            case -464543313:
               throw null;
            case 1530585919:
               return this.value;
            default:
               throw null;
         }
      }

      private long _native_api_14() {
         switch ((6984 * 6985 & 1) != 0 ? 1783087251 : 399843942) {
            case 399843942:
               return this.at;
            case 1783087251:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_e3f268 = new String[6];
         _b_bef058 = new byte[6][];
         _str_chunk_0();
         _sec_74dc();
      }

      private static String _jvm_bridge_16(ChargesService.Cached var0) {
         return ("ChargesService.Cached[value=" + (var0).value() + ", at=" + (var0).at() + "]");
      }

      private static int _jvm_bridge_17(ChargesService.Cached var0) {
         return java.util.Objects.hash((var0).value(), (var0).at());
      }

      private static boolean _jvm_bridge_18(ChargesService.Cached var0, Object var1) {
         return ((var1) instanceof ChargesService.Cached _o && java.util.Objects.equals((var0).value(), _o.value()) && java.util.Objects.equals((var0).at(), _o.at()));
      }
   }

   public interface Listener {
      void changed(UUID var1, long var2, String var4, String var5);
   }

   interface Reader<T> {
      T read(ResultSet var1) throws SQLException;
   }
}
