package t.me.bruhstudio.bruhfuncharges.db;

import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import t.me.bruhstudio.bruhfuncharges.api.ChargeBurn;
import t.me.bruhstudio.bruhfuncharges.api.ChargeEntry;

final class ChargesServiceHistory {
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
   private final Map<UUID, CachedValue<Map<String, Integer>>> purchasesCache = new java.util.concurrent.ConcurrentHashMap<>();
   private final Map<String, CachedValue<List<ChargeEntry>>> historyCache = new java.util.concurrent.ConcurrentHashMap<>();
   private final Map<String, CachedValue<List<ChargeBurn>>> burnsCache = new java.util.concurrent.ConcurrentHashMap<>();
   private static String[] _c_ebed63;
   private static byte[][] _b_8238db;

   private record CachedValue<T>(T value, long at) {
      boolean valid(long now) {
         return now - this.at < ChargesService.CACHE_MILLIS;
      }
   }

   ChargesServiceHistory(ChargesService var1) {
      this.owner = var1;
   }

   public List<ChargeEntry> history(UUID var1, int var2) {
      return this._native_api_19(var1, var2);
   }

   public List<ChargeBurn> upcomingBurns(UUID var1, int var2) {
      return this._native_api_20(var1, var2);
   }

   public ChargeBurn nextExpiry(UUID var1) {
      return this._native_api_21(var1);
   }

   public int purchased(UUID var1, String var2) {
      return this._native_api_22(var1, var2);
   }

   public int purchasedTotal(UUID var1) {
      return this._native_api_23(var1);
   }

   public void countedProducts(Collection<String> var1) {
      this._native_api_24(var1);
   }

   public Map<String, Integer> purchases(UUID var1) {
      return this._native_api_25(var1);
   }

   public void recordPurchase(UUID var1, String var2) {
      this._native_api_26(var1, var2);
   }

   public void resetPurchases(UUID var1) {
      this._native_api_27(var1);
   }

   private static ChargesService.Reader _lambda_bridge_11() {
      return _jvm_bridge_29();
   }

   private static void _sec_9b4751() {
   }

   static {
      _native_clinit_30();
   }

   private static String _str_34cbb9(int var0, int var1) {
      String var2 = _c_ebed63[var0];
      switch (var2 != null ? -1712450254 : 1965040991) {
         case -1712450254:
            return var2;
         case 1965040991:
            byte[] var3 = _b_8238db[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -52,
               66,
               -108,
               53,
               71,
               -78,
               -126,
               59,
               -57,
               126,
               15,
               39,
               -98,
               -38,
               -97,
               38,
               104,
               126,
               114,
               -76,
               24,
               -6,
               -90,
               -63,
               -47,
               -34,
               -72,
               -108,
               -32,
               -114,
               -51,
               53
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -313957173 : -649521544) {
                  case -649521544:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ebed63[var0] = var7;
                     return var7;
                  case -313957173:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2069326581) {
                        case 2069326581:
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
      _b_8238db[0] = new byte[]{
         54,
         -31,
         -30,
         100,
         -83,
         0,
         -104,
         91,
         29,
         -76,
         21,
         87,
         82,
         80,
         -47,
         83,
         -19,
         -72,
         35,
         -55,
         -33,
         120,
         -80,
         -11,
         11,
         87,
         -9,
         -14,
         42,
         13,
         -37,
         1,
         7,
         -59,
         -62,
         64,
         -128,
         55,
         -35,
         15,
         40,
         -54,
         122,
         126,
         23,
         84,
         -52,
         65,
         -75,
         -9,
         58,
         -39,
         -111,
         75,
         -44,
         -112,
         42,
         125,
         -94,
         -11,
         60,
         1,
         -109,
         28,
         90,
         -124,
         -31,
         115,
         -86,
         17,
         -22,
         15,
         44,
         -63,
         21,
         90,
         83,
         28,
         -31,
         119,
         -110,
         -37,
         104,
         -20,
         -8,
         81,
         -43,
         -127,
         88,
         7
      };
      _b_8238db[1] = new byte[]{
         97,
         -68,
         -43,
         -6,
         -6,
         93,
         -81,
         -48,
         84,
         -86,
         119,
         -61,
         20,
         77,
         -78,
         -55,
         -18,
         -75,
         22,
         76,
         -125,
         50,
         -12,
         42,
         91,
         73,
         -107,
         109,
         113,
         64,
         -78,
         -36,
         87,
         -39,
         -33,
         -19,
         -10,
         68,
         -81,
         -45,
         88,
         -79,
         97,
         -59,
         5,
         18,
         -78,
         -5,
         -34,
         -128,
         45,
         123,
         -58,
         52,
         -34,
         34,
         75,
         88,
         -118,
         62,
         95,
         123,
         -124,
         -97,
         87,
         -127,
         -23,
         -42,
         -53,
         108,
         -4,
         -18,
         88,
         -79,
         60,
         -110,
         64,
         46,
         -64,
         -24,
         -45,
         -105,
         95,
         124,
         -65,
         97,
         -50,
         51,
         95,
         12,
         -57,
         123,
         109,
         106,
         -95,
         -53,
         30,
         -39,
         -16,
         -37,
         -103,
         69,
         -58,
         -4,
         112,
         -111,
         34,
         -110
      };
      _b_8238db[2] = new byte[]{
         -29,
         44,
         -115,
         88,
         120,
         -51,
         -9,
         112,
         -44,
         32,
         52,
         123,
         -62,
         -73,
         -104,
         65,
         89,
         117,
         87,
         -23,
         22,
         -78,
         -101,
         -120,
         -34,
         -112,
         -98,
         -100,
         -53,
         -19,
         -35,
         79,
         -11,
         73,
         -76,
         104,
         82,
         -3,
         -22,
         44,
         -101,
         20,
         20,
         75,
         -62,
         -127,
         -72,
         97,
         112,
         32,
         68,
         -24,
         89,
         -18
      };
   }

   private static void _str_chunk_1() {
      _b_8238db[3] = new byte[]{
         -69,
         100,
         68,
         -66,
         32,
         -123,
         62,
         -123,
         -111,
         114,
         -9,
         -100,
         -39,
         -51,
         47,
         -56,
         47,
         114,
         -101,
         20,
         72,
         -71,
         124,
         93,
         -70,
         -16,
         4,
         42,
         -79,
         -97,
         50,
         -109,
         -119,
         82,
         109,
         -120,
         67,
         -122,
         86,
         -80,
         -79,
         88,
         -77,
         -100,
         -49,
         -48,
         103,
         -43,
         115
      };
      _b_8238db[4] = new byte[]{
         73,
         -30,
         32,
         28,
         -39,
         8,
         69,
         30,
         69,
         -60,
         -89,
         107,
         34,
         65,
         10,
         41,
         -52,
         -15,
         -26,
         -67,
         -89,
         60,
         52,
         -40,
         116,
         84,
         115,
         -40,
         92,
         18,
         69,
         61,
         117,
         -49,
         7,
         117,
         -85,
         63,
         10,
         34,
         101,
         -28,
         -63,
         107,
         4,
         117,
         52,
         31,
         -31,
         -61,
         -67,
         -25,
         -8,
         43,
         109,
         -100,
         52,
         16,
         16,
         -74,
         12,
         35,
         101,
         23,
         70,
         -32,
         58,
         26,
         -33,
         116,
         16,
         34,
         98,
         -12,
         -60,
         107,
         34,
         70,
         23,
         46,
         -47,
         -13,
         -31,
         -15,
         -12,
         80,
         14,
         -115,
         72,
         96,
         27,
         -71,
         120,
         37,
         10,
         10,
         69,
         -8,
         83,
         58,
         -28,
         41,
         11,
         35,
         54,
         -13,
         -121,
         62,
         60,
         64,
         83,
         123
      };
      _b_8238db[5] = new byte[]{-18, -13, -36, 83, 38, 22, -63, 81, -86, -108, 74, 64, -26, 122};
      _b_8238db[6] = new byte[]{24, 58, -105, -3, -117, -50, -43, -13, 19, 19, 29, -31, 86, -86, -100, -2, -14, 1, 100, 124, -50, -106, -93, 5};
      _b_8238db[7] = new byte[]{-98, -112, 88, 7, 86, 114, 88, 11, -56};
      _b_8238db[8] = new byte[]{80, 85, 114, -75, -108, -88, 103};
      _b_8238db[9] = new byte[]{80, -39, 62, -49, -49};
      _b_8238db[10] = new byte[]{10, -20, -15, 103, -127, 29};
   }

   private List<ChargeEntry> _native_api_19(UUID var1, int var2) {
      if ((9317 * 9318 & 1) != 0) {
         throw null;
      } else {
         String key = var1 + ":" + var2;
         long now = System.currentTimeMillis();
         CachedValue<List<ChargeEntry>> cached = this.historyCache.get(key);
         if (cached != null && cached.valid(now)) {
            return cached.value();
         }
         ChargesService var3 = this.owner;
         synchronized (var3) {
            now = System.currentTimeMillis();
            cached = this.historyCache.get(key);
            if (cached != null && cached.valid(now)) {
               return cached.value();
            }
            ArrayList<ChargeEntry> var5 = new ArrayList<>();

            try (PreparedStatement var6 = this.owner.db.prepareStatement(_str_34cbb9(0, 339404457))) {
               var6.setString(1820965507 ^ 1820965506, var1.toString());
               var6.setInt(-1734734333 ^ -1734734335, var2);

               try (ResultSet var7 = var6.executeQuery()) {
                  while (var7.next()) {
                     var5.add(
                        new ChargeEntry(
                           var7.getLong(-1765484047 ^ -1765484048),
                           var7.getLong(1062484928 ^ 1062484930),
                           var7.getString(278948259 ^ 278948256),
                           var7.getString(-202647960 + 202647964),
                           var7.getLong(-79007258 + 79007263)
                        )
                     );
                  }
               }
            } catch (SQLException var15) {
               throw _jvm_bridge_31(var15);
            }

            List<ChargeEntry> copy = List.copyOf(var5);
            this.historyCache.put(key, new CachedValue<>(copy, now));
            return copy;
         }
      }
   }

   private List<ChargeBurn> _native_api_20(UUID var1, int var2) {
      if ((929 * 930 & 1) != 0) {
         throw null;
      } else {
         String key = var1 + ":" + var2;
         long now = System.currentTimeMillis();
         CachedValue<List<ChargeBurn>> cached = this.burnsCache.get(key);
         if (cached != null && cached.valid(now)) {
            return cached.value();
         }
         ChargesService var3 = this.owner;
         synchronized (var3) {
            now = System.currentTimeMillis();
            cached = this.burnsCache.get(key);
            if (cached != null && cached.valid(now)) {
               return cached.value();
            }
            ArrayList<ChargeBurn> var5 = new ArrayList<>();

            try (PreparedStatement var6 = this.owner.db.prepareStatement(_str_34cbb9(1, -1978811394))) {
               var6.setString((192046278 ^ -192046277) + ((192046278 & -192046277) << 1), var1.toString());
               var6.setLong((217717228 ^ -217717226) + ((217717228 & -217717226) << 1), now);
               var6.setInt((194460272 ^ -194460269) + ((194460272 & -194460269) << 1), var2);

               try (ResultSet var7 = var6.executeQuery()) {
                  while (var7.next()) {
                     var5.add(
                        new ChargeBurn(
                           var7.getLong((217919843 ^ -217919842) + ((217919843 & -217919842) << 1)),
                           var7.getLong(-161657308 + 161657310),
                           var7.getString((43628568 ^ -43628565) + ((43628568 & -43628565) << 1))
                        )
                     );
                  }
               }
            } catch (SQLException var15) {
               throw _jvm_bridge_32(var15);
            }

            List<ChargeBurn> copy = List.copyOf(var5);
            this.burnsCache.put(key, new CachedValue<>(copy, now));
            return copy;
         }
      }
   }

   private ChargeBurn _native_api_21(UUID var1) {
      switch ((1460 * 1461 & 1) != 0 ? -855443114 : 912784507) {
         case -855443114:
            throw null;
         case 912784507:
            List var2 = _jvm_bridge_33(this, var1, (16998357 ^ -16998356) + ((16998357 & -16998356) << 1));

            return switch (var2.isEmpty() ? -657251559 : 645673550) {
               case -657251559 -> null;
               case 645673550 -> (ChargeBurn)var2.get(1116018313 ^ 1116018313);
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private int _native_api_22(UUID var1, String var2) {
      return this._native_api_25(var1).getOrDefault(var2, 0);
   }

   private int _native_api_23(UUID var1) {
      if ((6168 * 6169 & 1) != 0) {
         throw null;
      } else {
         int var4 = 0;

         for (Entry<String, Integer> var6 : _jvm_bridge_36(this, var1).entrySet()) {
            if (this.owner.counted.contains(var6.getKey())) {
               var4 += var6.getValue();
            }
         }

         return var4;
      }
   }

   private void _native_api_24(Collection<String> var1) {
      if ((551 * 552 & 1) != 0) {
         throw null;
      } else {
         ChargesService var2 = this.owner;
         synchronized (var2) {
            this.owner.counted = List.copyOf(var1);
         }
      }
   }

   private Map<String, Integer> _native_api_25(UUID var1) {
      if ((9357 * 9358 & 1) != 0) {
         throw null;
      } else {
         long now = System.currentTimeMillis();
         CachedValue<Map<String, Integer>> cached = this.purchasesCache.get(var1);
         if (cached != null && cached.valid(now)) {
            return cached.value();
         }
         ChargesService var2 = this.owner;
         synchronized (var2) {
            now = System.currentTimeMillis();
            cached = this.purchasesCache.get(var1);
            if (cached != null && cached.valid(now)) {
               return cached.value();
            }
            LinkedHashMap<String, Integer> var4 = new LinkedHashMap<>();

            try (PreparedStatement var5 = this.owner.db.prepareStatement(_str_34cbb9(3, -828611804))) {
               var5.setString(-27857581 + 27857582, var1.toString());

               try (ResultSet var6 = var5.executeQuery()) {
                  while (var6.next()) {
                     var4.put(var6.getString(-1554546615 ^ -1554546616), Integer.valueOf(var6.getInt(-1955266322 ^ -1955266324)));
                  }
               }
            } catch (SQLException var14) {
               throw _jvm_bridge_37(var14);
            }

            Map<String, Integer> copy = Map.copyOf(var4);
            this.purchasesCache.put(var1, new CachedValue<>(copy, now));
            return copy;
         }
      }
   }

   private void _native_api_26(UUID var1, String var2) {
      if ((8188 * 8189 & 1) != 0) {
         throw null;
      } else {
         ChargesService var3 = this.owner;
         synchronized (var3) {
            ChargesServiceSql var10000 = this.owner.chargesServiceSql;
            String var10001 = _str_34cbb9(4, 1827139276);
            Object[] var10002 = new Object[-93015812 + 93015814];
            var10002[1730788020 ^ 1730788020] = var1.toString();
            var10002[1936933288 ^ 1936933289] = var2;
            _jvm_bridge_38(var10000, var10001, var10002);
            this.purchasesCache.remove(var1);
         }
      }
   }

   private void _native_api_27(UUID var1) {
      if ((3924 * 3925 & 1) != 0) {
         throw null;
      } else {
         ChargesService var2 = this.owner;
         synchronized (var2) {
            if (var1 == null) {
               _jvm_bridge_39(
                  this.owner.chargesServiceSql,
                  new String(
                     new char[]{
                        (char)(25641 ^ 25709),
                        (char)('궚' ^ '귟'),
                        (char)('읪' ^ '윦'),
                        (char)(29865 ^ 29932),
                        (char)('\ueb5d' ^ '\ueb09'),
                        (char)(9904 ^ 9973),
                        (char)(25287 ^ 25319),
                        (char)(23469 ^ 23531),
                        (char)('\ud82e' ^ '\ud87c'),
                        (char)('齴' ^ '鼻'),
                        (char)('륢' ^ '뤯'),
                        (char)('\uebf7' ^ '\uebd7'),
                        (char)(7322 ^ 7402),
                        (char)('贸' ^ '赍'),
                        (char)('볡' ^ '벓'),
                        (char)('ꨉ' ^ 'ꩪ'),
                        (char)('\ue8f9' ^ '\ue891'),
                        (char)('웩' ^ '욈'),
                        (char)(16394 ^ 16505),
                        (char)(27865 ^ 27836),
                        (char)('ꐺ' ^ 'ꑉ')
                     }
                  ),
                  new Object[-267465567 + 267465567]
               );
            } else {
               ChargesServiceSql var10000 = this.owner.chargesServiceSql;
               String var10001 = new String(
                  new char[]{
                     (char)(28701 ^ 28761),
                     (char)(7308 ^ 7369),
                     (char)(21836 ^ 21760),
                     (char)('냓' ^ '낖'),
                     (char)('\ue984' ^ '\ue9d0'),
                     (char)(7428 ^ 7489),
                     (char)('衋' ^ '衫'),
                     (char)(22233 ^ 22175),
                     (char)('씁' ^ '앓'),
                     (char)(7025 ^ 6974),
                     (char)(31205 ^ 31144),
                     (char)('잣' ^ '잃'),
                     (char)('풊' ^ '퓺'),
                     (char)('覅' ^ '觰'),
                     (char)('왥' ^ '옗'),
                     (char)(6728 ^ 6699),
                     (char)(14847 ^ 14743),
                     (char)(22922 ^ 23019),
                     (char)(5851 ^ 5800),
                     (char)('醼' ^ '釙'),
                     (char)(24258 ^ 24241),
                     (char)(26529 ^ 26497),
                     (char)(11804 ^ 11851),
                     (char)(15726 ^ 15654),
                     (char)(5669 ^ 5728),
                     (char)(16746 ^ 16696),
                     (char)('鄿' ^ '酺'),
                     (char)(13295 ^ 13263),
                     (char)(27957 ^ 27968),
                     (char)('\udcbe' ^ '\udccb'),
                     (char)('\ue47e' ^ '\ue417'),
                     (char)(22902 ^ 22802),
                     (char)('ꕻ' ^ 'ꕆ'),
                     (char)('颶' ^ '颉')
                  }
               );
               Object[] var10002 = new Object[(5591189 ^ -5591188) + ((5591189 & -5591188) << 1)];
               var10002[885676894 ^ 885676894] = var1.toString();
               _jvm_bridge_40(var10000, var10001, var10002);
            }
            if (var1 == null) {
               this.purchasesCache.clear();
            } else {
               this.purchasesCache.remove(var1);
            }
         }
      }
   }

   private static Integer _native_api_28(ResultSet var0) throws SQLException {
      switch ((7987 * 7988 & 1) != 0 ? 252069660 : 1831080057) {
         case 252069660:
            throw null;
         case 1831080057:
            return var0.getInt(1718941567 ^ 1718941566);
         default:
            throw null;
      }
   }

   private static ChargesService.Reader _jvm_bridge_29() {
      return var0 -> _native_api_28(var0);
   }

   private static void _native_clinit_30() {
      _c_ebed63 = new String[11];
      _b_8238db = new byte[11][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_9b4751();
   }

   private static IllegalStateException _jvm_bridge_31(SQLException var0) {
      return ChargesServiceSql.fail(var0);
   }

   private static IllegalStateException _jvm_bridge_32(SQLException var0) {
      return ChargesServiceSql.fail(var0);
   }

   private static List _jvm_bridge_33(ChargesServiceHistory var0, UUID var1, int var2) {
      return var0.upcomingBurns(var1, var2);
   }

   private static ChargesService.Reader _jvm_bridge_34() {
      return _lambda_bridge_11();
   }

   private static Object _jvm_bridge_35(ChargesServiceSql var0, String var1, ChargesService.Reader var2, Object var3, Object[] var4) {
      return var0.query(var1, var2, var3, var4);
   }

   private static Map<String, Integer> _jvm_bridge_36(ChargesServiceHistory var0, UUID var1) {
      return var0.purchases(var1);
   }

   private static IllegalStateException _jvm_bridge_37(SQLException var0) {
      return ChargesServiceSql.fail(var0);
   }

   private static void _jvm_bridge_38(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static void _jvm_bridge_39(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }

   private static void _jvm_bridge_40(ChargesServiceSql var0, String var1, Object[] var2) {
      var0.update(var1, var2);
   }
}
