package t.me.bruhstudio.bruhfuncharges.db;

import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import t.me.bruhstudio.bruhfuncharges.config.Settings;

final class ChargesServiceExpiry {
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
   private final ChargesService owner;
   private static String[] _c_2dac08;
   private static byte[][] _b_41cf6b;

   ChargesServiceExpiry(ChargesService var1) {
      this.owner = var1;
   }

   public List<ChargesService.Burned> burnExpired() {
      return this._native_api_13();
   }

   void record(UUID var1, long var2, String var4, String var5) {
      this._native_api_14(var1, var2, var4, var5);
   }

   void touched(UUID var1, long var2, String var4, String var5) {
      this._native_api_15(var1, var2, var4, var5);
   }

   private static Runnable _lambda_bridge_5(ChargesService.Listener var0, UUID var1, long var2, String var4, String var5) {
      switch ((7474 * 7475 & 1) != 0 ? 40244856 : -1757855085) {
         case -1757855085:
            return _jvm_bridge_17(var0, var1, var2, var4, var5);
         case 40244856:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_a53a30() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_9de8e8(int var0, int var1) {
      String var2 = _c_2dac08[var0];
      switch (var2 != null ? -1564577409 : 1304126196) {
         case -1564577409:
            return var2;
         case 1304126196:
            byte[] var3 = _b_41cf6b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               10, -23, -88, 70, 3, -85, -68, -79, 87, 90, -125, -113, -72, 109, -38, -95, -110, 14, 87, 74, 122, 22, 45, -27, -1, 1, 49, -32, -59, 122, -7, 36
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -333858519 : -600911228) {
                  case -600911228:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_2dac08[var0] = var7;
                     return var7;
                  case -333858519:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1648568883) {
                        case -1648568883:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_41cf6b[0] = new byte[]{
         -93,
         -76,
         20,
         125,
         -70,
         -25,
         108,
         -70,
         -40,
         43,
         23,
         -35,
         98,
         38,
         127,
         -110,
         64,
         119,
         -54,
         91,
         -11,
         96,
         -87,
         -78,
         37,
         95,
         -109,
         -47,
         114,
         66,
         107,
         59,
         -124,
         -110,
         48,
         93,
         -118,
         -109,
         27,
         -121,
         -24,
         16,
         54,
         -47,
         39,
         13,
         90,
         -74,
         26,
         115,
         -44,
         107,
         -31,
         122,
         -29,
         -85,
         37,
         88,
         -113,
         -38,
         31,
         7,
         113,
         42,
         -103,
         -125,
         61,
         75,
         -90,
         -46,
         56,
         -13,
         -112,
         125,
         83,
         -74,
         16,
         58,
         127,
         -113,
         72,
         84,
         -2,
         20,
         -11,
         123,
         -76,
         -1
      };
      _b_41cf6b[1] = new byte[]{
         -47,
         -38,
         35,
         -29,
         -56,
         -104,
         91,
         23,
         -102,
         99,
         9,
         79,
         69,
         122,
         105,
         34,
         101,
         29,
         -29,
         -118,
         -78,
         40,
         -81,
         87,
         37,
         87,
         -109,
         120,
         42,
         101,
         76,
         -95,
         -26,
         -64,
         14,
         -46,
         -94,
         -19,
         91,
         16,
         -122,
         104,
         100,
         10,
         95,
         107,
         116,
         51,
         104,
         11,
         -49,
         -53,
         -111,
         92,
         -41,
         58
      };
      _b_41cf6b[2] = new byte[]{
         -39,
         96,
         100,
         65,
         -53,
         56,
         3,
         -70,
         -125,
         -55,
         83,
         -19,
         74,
         -61,
         54,
         -105,
         103,
         -69,
         -79,
         32,
         -107,
         -92,
         -37,
         -61,
         73,
         -26,
         -38,
         -47,
         115,
         -99,
         2,
         3,
         -4,
         90,
         86,
         40,
         -71,
         7,
         74,
         -99,
         -87,
         -79,
         60,
         -66,
         77,
         -33,
         55,
         -128,
         109,
         -27,
         -24,
         106,
         -127,
         -67,
         -45,
         -55,
         6,
         -93,
         -121,
         -126,
         9,
         -4,
         42,
         51,
         -43,
         125,
         31,
         59,
         -75,
         83,
         15,
         -52,
         -31,
         -94,
         48,
         -14,
         14,
         -107,
         108
      };
   }

   private static void _str_chunk_1() {
      _b_41cf6b[3] = new byte[]{
         -5,
         -1,
         -77,
         -89,
         -30,
         -67,
         -53,
         83,
         -80,
         70,
         -103,
         11,
         101,
         87,
         -2,
         113,
         72,
         47,
         121,
         -50,
         -104,
         13,
         63,
         19,
         15,
         114,
         19,
         49,
         25,
         77,
         -109,
         -65,
         -97,
         -5,
         -79,
         -90,
         -106,
         -111,
         -113,
         53,
         -84,
         70,
         -128,
         11,
         68,
         112,
         -83,
         45,
         116,
         24,
         76,
         -85,
         -116,
         17,
         90,
         40,
         46,
         114,
         32,
         22,
         63,
         100,
         -114,
         -24,
         -42,
         -55,
         -117,
         -115,
         -60,
         -127,
         -53,
         66,
         -86,
         76,
         -122,
         110,
         45,
         75,
         -8,
         108,
         67,
         96,
         63,
         -50,
         -128,
         23,
         62,
         4,
         24,
         114,
         36,
         29,
         80,
         64,
         -54,
         -96,
         -5,
         -1,
         -84,
         -95,
         -106,
         -76,
         -94,
         88,
         -85,
         93,
         -12,
         20,
         36
      };
      _b_41cf6b[4] = new byte[]{-124, -91, -31, 37, -50, -14, -2, -34, -106, 77, -57, -19, 108, 48};
      _b_41cf6b[5] = new byte[]{36, -96, 58, 70, 53, -26, 122, -79, 121, 6, 0, -127, -118, 44, 72, -79, -14, 64, -48, 74, 86, 75, -71, -23};
      _b_41cf6b[6] = new byte[]{-34, 95, 103, -8, -108, 15, 101, 13, -34};
      _b_41cf6b[7] = new byte[]{-81, 90, -72, 14, -23, 21, -81};
      _b_41cf6b[8] = new byte[]{112, -111, -121, -88, 109};
      _b_41cf6b[9] = new byte[]{-58, 106, -33, -33, -49, 41};
   }

   private List<ChargesService.Burned> _native_api_13() {
      if ((7086 * 7087 & 1) != 0) {
         throw null;
      } else {
         synchronized (this.owner) {
            long var2 = System.currentTimeMillis();
            LinkedHashMap var4 = new LinkedHashMap();

            try (PreparedStatement var5 = this.owner.db.prepareStatement(_str_9de8e8(0, 2129664250))) {
               var5.setLong(1318382734 ^ 1318382735, var2);

               try (ResultSet var6 = var5.executeQuery()) {
                  while (var6.next()) {
                     var4.put(
                        UUID.fromString(var6.getString((69262588 ^ -69262587) + ((69262588 & -69262587) << 1))),
                        Long.valueOf(var6.getLong(-1324665638 ^ -1324665640))
                     );
                  }
               }
            } catch (SQLException var14) {
               throw _jvm_bridge_19(var14);
            }

            if (var4.isEmpty()) {
               return List.of();
            } else {
               ChargesServiceSql var10000 = this.owner.chargesServiceSql;
               String var10001 = _str_9de8e8(1, -523798881);
               Object[] var10002 = new Object[(149182699 ^ -149182698) + ((149182699 & -149182698) << 1)];
               var10002[1621381434 ^ 1621381434] = var2;
               _jvm_bridge_20(var10000, var10001, var10002);
               ArrayList var16 = new ArrayList();

               for (Entry var7 : var4.entrySet()) {
                  _jvm_bridge_21(
                     this,
                     (UUID)var7.getKey(),
                     -(Long)var7.getValue(),
                     new String(new char[]{(char)('隼' ^ '雾'), (char)('꘤' ^ '꙱'), (char)('\ue87d' ^ '\ue82f'), (char)(24617 ^ 24679)}),
                     new String(new char[]{(char)(8330 ^ 8424), (char)(10093 ^ 10008), (char)('轌' ^ '輾'), (char)(14563 ^ 14477)})
                  );
                  var16.add(new ChargesService.Burned((UUID)var7.getKey(), (Long)var7.getValue()));
               }

               return var16;
            }
         }
      }
   }

   private void _native_api_14(UUID var1, long var2, String var4, String var5) {
      switch ((5626 * 5627 & 1) != 0 ? 1313797843 : 1875566499) {
         case 1313797843:
            throw null;
         case 1875566499:
            this.owner.cache.remove(var1);
            long var6 = _jvm_bridge_22(this.owner.chargesServiceBalances, var1);
            ChargesServiceSql var10000 = this.owner.chargesServiceSql;
            String var10001 = _str_9de8e8(2, 1117767578);
            Object[] var10002 = new Object[-1173337802 ^ -1173337808];
            var10002[(235014888 ^ -235014888) + ((235014888 & -235014888) << 1)] = var1.toString();
            var10002[1401338743 ^ 1401338742] = System.currentTimeMillis();
            var10002[-1779560990 ^ -1779560992] = var2;
            var10002[-41512863 + 41512866] = var4;
            var10002[-34872400 + 34872404] = var5;
            var10002[(159507852 ^ -159507847) + ((159507852 & -159507847) << 1)] = var6;
            _jvm_bridge_23(var10000, var10001, var10002);
            var10000 = this.owner.chargesServiceSql;
            var10001 = _str_9de8e8(3, -1537780811);
            var10002 = new Object[-1006823436 ^ -1006823433];
            var10002[-1162761096 ^ -1162761096] = var1.toString();
            var10002[-249329085 + 249329086] = var1.toString();
            var10002[-118772417 + 118772419] = _jvm_bridge_24(this.owner.settings);
            _jvm_bridge_25(var10000, var10001, var10002);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_15(UUID var1, long var2, String var4, String var5) {
      switch ((8603 * 8604 & 1) != 0 ? -2132137625 : -387386627) {
         case -2132137625:
            throw null;
         case -387386627:
            this.owner.cache.remove(var1);
            ChargesService.Listener var6 = this.owner.changed;
            switch (Bukkit.isPrimaryThread() ? -415164187 : 501573840) {
               case -415164187:
                  var6.changed(var1, var2, var4, var5);
                  switch (1697155880) {
                     case 1697155880:
                        return;
                     default:
                        throw null;
                  }
               case 501573840:
                  Bukkit.getScheduler().runTask(this.owner.plugin, _jvm_bridge_26(var6, var1, var2, var4, var5));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_16(ChargesService.Listener var0, UUID var1, long var2, String var4, String var5) {
      switch ((1810 * 1811 & 1) != 0 ? 230942675 : -1701040276) {
         case -1701040276:
            var0.changed(var1, var2, var4, var5);
            return;
         case 230942675:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_17(ChargesService.Listener var0, UUID var1, long var2, String var4, String var5) {
      return () -> _native_api_16(var0, var1, var2, var4, var5);
   }

   private static void _native_clinit_18() {
      _c_2dac08 = new String[10];
      _b_41cf6b = new byte[10][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_a53a30();
   }

   private static IllegalStateException _jvm_bridge_19(SQLException var0) {
      return ChargesServiceSql.fail(var0);
   }

   private static void _jvm_bridge_20(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static void _jvm_bridge_21(ChargesServiceExpiry var0, UUID var1, long var2, String var4, String var5) {
      var0.record(var1, var2, var4, var5);
   }

   private static long _jvm_bridge_22(ChargesServiceBalances var0, UUID var1) {
      return var0.balance(var1);
   }

   private static void _jvm_bridge_23(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static int _jvm_bridge_24(Settings var0) {
      return var0.historyKept();
   }

   private static void _jvm_bridge_25(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static Runnable _jvm_bridge_26(ChargesService.Listener var0, UUID var1, long var2, String var4, String var5) {
      return _lambda_bridge_5(var0, var1, var2, var4, var5);
   }
}
