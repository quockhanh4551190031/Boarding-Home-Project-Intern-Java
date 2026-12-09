package tqkhanh.project.boardinghomeproject.config;

import java.util.List;

/**
 * Danh mục tham khảo từ các tin cho thuê công khai. Mã phường lấy theo
 * Quyết định 19/2025/QĐ-TTg. Tọa độ chỉ dùng để đặt ghim gần đúng.
 */
final class VietnamRentalSeedData {

    private static final String HA_NOI = "Thành phố Hà Nội";
    private static final String HO_CHI_MINH = "Thành phố Hồ Chí Minh";
    private static final String KHANH_HOA = "Tỉnh Khánh Hòa";
    private static final String GIA_LAI = "Tỉnh Gia Lai";
    private static final String DA_NANG = "Thành phố Đà Nẵng";
    private static final long SEED_VND_PER_USD = 26_000;

    record Ward(String code, String name, String province) {}

    record House(String name, String streetAddress, String locality, Ward ward,
                 double latitude, double longitude, String sourceUrl, String photoUrl,
                 String additionalPhotoUrl, List<Listing> rooms) {}

    record Listing(int sourceId, long vndPerMonth, Integer usdPerMonth, int bedrooms, int bathrooms,
                   double area, String sourceUrl, String photoUrl, String additionalPhotoUrl) {}

    private static final Ward HAI_BA_TRUNG = new Ward("00256", "Phường Hai Bà Trưng", HA_NOI);
    private static final Ward CAU_GIAY = new Ward("00166", "Phường Cầu Giấy", HA_NOI);
    private static final Ward XUAN_DINH = new Ward("00611", "Phường Xuân Đỉnh", HA_NOI);
    private static final Ward CHO_QUAN = new Ward("27301", "Phường Chợ Quán", HO_CHI_MINH);
    private static final Ward BAN_CO = new Ward("27154", "Phường Bàn Cờ", HO_CHI_MINH);
    private static final Ward DUC_NHUAN = new Ward("27043", "Phường Đức Nhuận", HO_CHI_MINH);
    private static final Ward CAU_ONG_LANH = new Ward("26758", "Phường Cầu Ông Lãnh", HO_CHI_MINH);
    private static final Ward BAC_NHA_TRANG = new Ward("22333", "Phường Bắc Nha Trang", KHANH_HOA);
    private static final Ward NHA_TRANG = new Ward("22366", "Phường Nha Trang", KHANH_HOA);
    private static final Ward QUY_NHON_NAM = new Ward("21592", "Phường Quy Nhơn Nam", GIA_LAI);
    private static final Ward QUY_NHON = new Ward("21583", "Phường Quy Nhơn", GIA_LAI);
    private static final Ward AN_HAI = new Ward("20275", "Phường An Hải", DA_NANG);
    private static final Ward HAI_CHAU = new Ward("20242", "Phường Hải Châu", DA_NANG);

    static final List<Ward> WARDS = List.of(
            HAI_BA_TRUNG, CAU_GIAY, XUAN_DINH, CHO_QUAN,
            BAN_CO, DUC_NHUAN, CAU_ONG_LANH, BAC_NHA_TRANG,
            NHA_TRANG, QUY_NHON_NAM, QUY_NHON, AN_HAI,
            HAI_CHAU
    );

    static final List<House> HOUSES = List.of(
            new House("Atlanta Residences Hanoi", "49 Hàng Chuối", "Hà Nội", HAI_BA_TRUNG, 21.01614, 105.85798,
                    "https://hanoirealestate.com.vn/serviced-apartments-in-hai-ba-trung-district/atlanta-serviced-apartment-hanoi.25.html",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/atlanta-serviced-apartment-hanoi_20264251257371.webp",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/atlanta-residence-hanoi_20164131112114.webp",
                    List.of(
                            usd(10712, 2_400, 3, 2, 165),
                            usd(10711, 1_950, 2, 2, 120),
                            usd(10709, 1_400, 1, 1, 85),
                            usd(10708, 1_000, 1, 1, 55),
                            usd(641, 2_000, 2, 2, 125)
                    )),

            new House("Novotel Suites Hanoi", "5 Duy Tân", "Hà Nội", CAU_GIAY, 21.030325, 105.78534,
                    "https://hanoirealestate.com.vn/serviced-apartments-in-cau-giay-district/novotel-suites-hanoi-serviced-apartment.45.html",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/novotel-suites-hanoi-serviced-apartment_201759168351.webp",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/novotel-suites-hanoi-serviced-apartment_201759168362-800x520.webp",
                    List.of(
                            usd(1971, 5_302, 1, 1, 105),
                            usd(1970, 3_760, 2, 2, 72),
                            usd(1969, 5_300, 3, 2, 104),
                            usd(1963, 2_089, 1, 1, 32),
                            usd(1962, 5_556, 2, 2, 107)
                    )),

            new House("Indochina Plaza Hanoi", "241 Xuân Thủy", "Hà Nội", CAU_GIAY, 21.036, 105.78246,
                    "https://hanoirealestate.com.vn/apartment-building-in-cau-giay-dist/indochina-plaza-apartments-hanoi.11.html",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/indochina-plaza-hanoi_20131112956101.webp",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/indochina-plaza-hanoi_20131112956102.webp",
                    List.of(
                            usd(2467, 2_700, 3, 3, 217),
                            usd(2293, 1_400, 2, 2, 98),
                            usd(1974, 1_200, 2, 2, 92),
                            usd(1875, 1_600, 3, 2, 117),
                            usd(1726, 2_000, 3, 2, 154)
                    )),

            new House("Kosmo Tây Hồ", "161 Xuân La", "Hà Nội", XUAN_DINH, 21.06599, 105.80472,
                    "https://hanoirealestate.com.vn/apartment-building-in-tay-ho-dist/kosmo-tay-ho-apartment.59.html",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/kosmo-tay-ho-apartment_2020527179441.webp",
                    "https://hanoirealestate.com.vn/wp-content/uploads/2026/09/kosmo-tay-ho-apartment_2020527179442-800x520.webp",
                    List.of(
                            usd(10797, 1_800, 4, 3, 190),
                            usd(5763, 1_100, 3, 2, 120),
                            usd(4324, 850, 3, 2, 120),
                            usd(4322, 650, 2, 2, 88),
                            usd(3860, 900, 1, 1, 102)
                    )),

            new House("Joo House Nguyễn Văn Cừ", "139 Nguyễn Văn Cừ", "TP.HCM", CHO_QUAN, 10.7575373, 106.684366,
                    "https://www.joohouse.vn/toa-nha/2/phong",
                    "https://www.joohouse.vn/static/uploads/rooms/15/5e4cc2ecfd57428581b079cf24dbcdd8.jpg?v=1787695076",
                    null,
                    List.of(
                            joo(15, 12_500_000, 0, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/15/5e4cc2ecfd57428581b079cf24dbcdd8.jpg?v=1787695076",
                                    "https://www.joohouse.vn/phong/15/anh/lon/2a9295d3968e451fa8b9eadf1796bded.jpg"),
                            joo(16, 14_000_000, 1, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/16/d9bb823ef308460a8fbc0dfa4ec4aa50.jpg?v=1787733216",
                                    "https://www.joohouse.vn/phong/16/anh/lon/5a09251bb9b54d59ae7b6056a316c1da.jpg"),
                            joo(17, 7_000_000, 0, 16,
                                    "https://www.joohouse.vn/static/uploads/rooms/17/b39156bc4d5b4f55a1ca834908579ffe.jpg?v=1787742417",
                                    "https://www.joohouse.vn/phong/17/anh/lon/ad2186d372a043488ef768cd7f06a95d.jpg"),
                            joo(18, 16_000_000, 1, 45,
                                    "https://www.joohouse.vn/static/uploads/rooms/18/bd16690b965243e69d0bb26299e7e96c.jpg?v=1787747860",
                                    "https://www.joohouse.vn/phong/18/anh/lon/4df919e8e5cd45719d9f09b602410a37.jpg"),
                            joo(19, 14_000_000, 1, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/19/87133363537e459f8392e3518ab6afa8.jpg?v=1787743625",
                                    "https://www.joohouse.vn/phong/19/anh/lon/d3ae8b9e96554d5ca60d7ec0f397930a.jpg")
                    )),

            new House("Joo House Điện Biên Phủ", "409 Điện Biên Phủ", "TP.HCM", BAN_CO, 10.7728986, 106.6794795,
                    "https://www.joohouse.vn/toa-nha/9/phong",
                    "https://www.joohouse.vn/static/uploads/rooms/83/e22d63f19b1b46b1b1aef5171aa4cd39.jpg?v=1788295995",
                    null,
                    List.of(
                            joo(83, 9_000_000, 0, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/83/e22d63f19b1b46b1b1aef5171aa4cd39.jpg?v=1788295995",
                                    "https://www.joohouse.vn/phong/83/anh/lon/c73c22a0761541099ed1392872a89343.jpg"),
                            joo(87, 14_000_000, 1, 50,
                                    "https://www.joohouse.vn/static/uploads/rooms/87/1136c65d702f460c9a00cc55eaa530a1.jpg?v=1788298065",
                                    "https://www.joohouse.vn/phong/87/anh/lon/5e5614e22dc741159a16b34a5b49e5f7.jpg"),
                            joo(84, 9_500_000, 0, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/84/70bfcdd08c5343019065bb94c1a6bb25.jpg?v=1788296793",
                                    "https://www.joohouse.vn/phong/84/anh/lon/0acd7de5f02a4ac6885e25df64728101.jpg"),
                            joo(88, 14_000_000, 1, 50,
                                    "https://www.joohouse.vn/static/uploads/rooms/88/4fd13ad8e0994176b5e5c4d60f7379b4.jpg?v=1788298593",
                                    "https://www.joohouse.vn/phong/88/anh/lon/dcfe41f7fc4144099388a9f69239f7bd.jpg"),
                            joo(85, 9_500_000, 0, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/85/731ae2c212e948fdb8debb8bc681a3a1.jpg?v=1788297157",
                                    "https://www.joohouse.vn/phong/85/anh/lon/71bdb633f9f14187b63ec261e360057b.jpg")
                    )),

            new House("Joo House Nguyễn Văn Đậu", "40B2 Nguyễn Văn Đậu", "TP.HCM", DUC_NHUAN, 10.8056091, 106.6871396,
                    "https://www.joohouse.vn/toa-nha/1/phong",
                    "https://www.joohouse.vn/static/uploads/rooms/1/4354bc85965145a3ba8d1c96ddaccf69.jpg?v=1787865198",
                    null,
                    List.of(
                            joo(1, 9_000_000, 0, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/1/4354bc85965145a3ba8d1c96ddaccf69.jpg?v=1787865198",
                                    "https://www.joohouse.vn/phong/1/anh/lon/0ac8f21f941a436280a9593fb50d2ed4.jpg"),
                            joo(2, 10_000_000, 1, 40,
                                    "https://www.joohouse.vn/static/uploads/rooms/2/1db7adf26df048fbb34830712bc18d0b.jpg?v=1787865689",
                                    "https://www.joohouse.vn/phong/2/anh/lon/b11313a24aa9469d8ae790b31fc800f1.jpg"),
                            joo(3, 13_000_000, 1, 40,
                                    "https://www.joohouse.vn/static/uploads/rooms/3/e7a557d9b8c244209b532c960d4b0639.jpg?v=1787865995",
                                    "https://www.joohouse.vn/phong/3/anh/lon/710bcb85a9744508b3a02269ac00a120.jpg"),
                            joo(4, 13_800_000, 1, 50,
                                    "https://www.joohouse.vn/static/uploads/rooms/4/fd52ad051fe14328922791989a060e8a.jpg?v=1787866270",
                                    "https://www.joohouse.vn/phong/4/anh/lon/0a24224b028845c9bab75917b4ab08b1.jpg"),
                            joo(8, 14_000_000, 1, 50,
                                    "https://www.joohouse.vn/static/uploads/rooms/8/f542ccdb6f01485c8954b44e4ddd517b.jpg?v=1787864009",
                                    "https://www.joohouse.vn/phong/8/anh/lon/0efc0180003046659dc02c20a453a6ba.jpg")
                    )),

            new House("Joo House Trần Đình Xu", "55/26 Trần Đình Xu", "TP.HCM", CAU_ONG_LANH, 10.7603796, 106.6901454,
                    "https://www.joohouse.vn/toa-nha/5/phong",
                    "https://www.joohouse.vn/static/uploads/rooms/110/20eacb7505e44b90a421671ba96ebc76.jpg?v=1788720708",
                    null,
                    List.of(
                            joo(110, 16_000_000, 1, 52,
                                    "https://www.joohouse.vn/static/uploads/rooms/110/20eacb7505e44b90a421671ba96ebc76.jpg?v=1788720708",
                                    "https://www.joohouse.vn/phong/110/anh/lon/42ebe117a52943f4915065348e9ce3ea.jpg"),
                            joo(111, 15_500_000, 1, 52,
                                    "https://www.joohouse.vn/static/uploads/rooms/111/ada02fe618f14bf19c82e027757559bf.jpg?v=1788720958",
                                    "https://www.joohouse.vn/phong/111/anh/lon/029cbf0ef3704bc28aea6134bb7ca3e4.jpg"),
                            joo(55, 19_000_000, 2, 55,
                                    "https://www.joohouse.vn/static/uploads/rooms/55/81fb5b3c75794afda6a53f9647fa8d26.jpg?v=1788093508",
                                    "https://www.joohouse.vn/phong/55/anh/lon/949ce60375974a37a4d631559d7b31bb.jpg"),
                            joo(64, 14_000_000, 1, 35,
                                    "https://www.joohouse.vn/static/uploads/rooms/64/4ee7e66e29ef4dd0bfa8c78b207782aa.jpg?v=1788290067",
                                    "https://www.joohouse.vn/phong/64/anh/lon/52e1b27c36434c5ab44309e306b4f74a.jpg"),
                            joo(54, 18_000_000, 2, 55,
                                    "https://www.joohouse.vn/static/uploads/rooms/54/d8b832d26e8b45a18847d9ba3e6b22da.jpg?v=1788092963",
                                    "https://www.joohouse.vn/phong/54/anh/lon/4b4c431406f644a597e4ce4bf7946d78.jpg")
                    )),

            new House("Scenia Bay Nha Trang", "25–26 Phạm Văn Đồng", "Nha Trang", BAC_NHA_TRANG, 12.2811711, 109.2015432,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-scenia-bay-nha-trang",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/09/22/20260922212045-d3d9_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/09/22/20260922212045-0156_wm.jpg",
                    List.of(
                            vnd(46332743, 17_500_000, 0, 1, 45),
                            vnd(46371121, 16_000_000, 0, 0, 40),
                            vnd(46364092, 18_000_000, 1, 1, 64),
                            vnd(46234809, 15_500_000, 1, 1, 65),
                            vnd(134817346, 30_000_000, 2, 2, 77,
                                    "https://www.nhatot.com/thue-can-ho-chung-cu-thanh-pho-nha-trang-khanh-hoa/134817346.htm")
                    )),

            new House("Gold Coast Nha Trang", "01 Trần Hưng Đạo", "Nha Trang", NHA_TRANG, 12.2482338, 109.1951162,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-gold-coast-nha-trang",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/11/08/20261108080509-b225_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/11/08/20261108080510-25ef_wm.jpg",
                    List.of(
                            vnd(46518720, 60_000_000, 4, 3, 180),
                            vnd(46067294, 25_000_000, 2, 2, 70),
                            vnd(36305984, 15_000_000, 1, 1, 52),
                            vnd(46600673, 15_000_000, 0, 1, 51.6),
                            vnd(46521639, 40_000_000, 2, 3, 120)
                    )),

            new House("Mường Thanh Viễn Triều", "03–05 Phạm Văn Đồng", "Nha Trang", BAC_NHA_TRANG, 12.2739933, 109.2013551,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-muong-thanh-vien-trieu",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/10/30/20261030164654-1808_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/10/30/20261030164654-236d_wm.jpg",
                    List.of(
                            vnd(46486403, 45_000_000, 3, 2, 140),
                            vnd(37875669, 9_000_000, 0, 1, 40),
                            vnd(46525442, 28_000_000, 3, 2, 88),
                            vnd(37935367, 12_000_000, 2, 2, 60),
                            vnd(45905320, 26_000_000, 2, 2, 66)
                    )),

            new House("The Costa Nha Trang", "32–34 Trần Phú", "Nha Trang", NHA_TRANG, 12.2446696, 109.1958023,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-the-costa-nha-trang",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/11/03/20261103091910-c504_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/11/03/20261103091910-d024_wm.jpg",
                    List.of(
                            vnd(46497129, 55_000_000, 2, 2, 144),
                            vnd(40324773, 21_000_000, 1, 1, 62),
                            vnd(46474262, 17_000_000, 1, 1, 65),
                            vnd(46486776, 55_000_000, 2, 2, 143),
                            vnd(46010087, 33_000_000, 1, 1, 95)
                    )),

            new House("FLC Sea Tower Quy Nhơn", "44 Võ Thị Yến", "Quy Nhơn", QUY_NHON_NAM, 13.7554047, 109.2151813,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-flc-seatower",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2024/04/17/20240417211209-608e_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2024/04/17/20240417211110-85af_wm.jpg",
                    List.of(
                            vnd(39050071, 7_500_000, 1, 1, 45),
                            vnd(45577797, 6_000_000, 1, 1, 46),
                            vnd(46343644, 7_500_000, 1, 1, 46),
                            vnd(46208672, 6_500_000, 1, 1, 46),
                            vnd(45790448, 7_000_000, 1, 1, 45)
                    )),

            new House("Altara Residences Quy Nhơn", "76 Trần Hưng Đạo", "Quy Nhơn", QUY_NHON, 13.7736463, 109.2413769,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-altara-residences",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2025/03/06/20250306104506-923b_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2025/03/06/20250306104506-2c51_wm.jpg",
                    List.of(
                            vnd(42954925, 11_000_000, 2, 2, 65),
                            vnd(42303849, 8_000_000, 1, 1, 52),
                            vnd(45172456, 12_000_000, 2, 2, 65),
                            vnd(46208549, 7_000_000, 1, 1, 45),
                            vnd(46208591, 10_000_000, 2, 1, 70)
                    )),

            new House("TMS Luxury Hotel & Residences", "28 Nguyễn Huệ", "Quy Nhơn", QUY_NHON, 13.7703788, 109.2329582,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-tms-luxury-hotel-residences",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/03/14/20260314085524-e9c8_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/05/20/20260520092527-1384_wm.jpg",
                    List.of(
                            vnd(39050214, 8_500_000, 1, 1, 60),
                            vnd(44066604, 7_500_000, 1, 1, 46),
                            vnd(46605149, 8_000_000, 2, 1, 60),
                            vnd(46379629, 11_000_000, 2, 1, 60),
                            vnd(46030526, 8_000_000, 0, 1, 50)
                    )),

            new House("Phú Tài Residence", "Đường Lê Đức Thọ, khu dân cư Hồ sinh thái Đầm Đống Đa", "Quy Nhơn", QUY_NHON, 13.7784087, 109.2348323,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-phu-tai-residence",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/10/17/20261017164503-d212_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/10/17/20261017164503-cbd1_wm.jpg",
                    List.of(
                            vnd(46436335, 9_000_000, 2, 2, 65),
                            vnd(43127816, 11_000_000, 2, 2, 65),
                            vnd(42303705, 12_000_000, 3, 2, 96),
                            vnd(46208660, 12_000_000, 3, 2, 87),
                            vnd(46208628, 7_500_000, 2, 2, 65)
                    )),

            new House("The Monarchy", "Đường An Trung 2", "Đà Nẵng", AN_HAI, 16.0550961, 108.233066,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-the-monarchy",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/12/03/20261203200430-355e_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/12/03/20261203200432-273b_wm.jpg",
                    List.of(
                            vnd(46630883, 17_000_000, 2, 2, 80),
                            vnd(46654412, 17_000_000, 2, 2, 84),
                            vnd(46656025, 27_000_000, 3, 2, 110),
                            vnd(45917844, 16_990_000, 2, 2, 68),
                            vnd(46638154, 16_000_000, 1, 1, 65)
                    )),

            new House("Hiyori Garden Tower", "Lô 2-A2 Võ Văn Kiệt", "Đà Nẵng", AN_HAI, 16.0612627, 108.2356203,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-hiyori-garden-tower",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/12/01/20261201091729-3e58_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/12/01/20261201091826-f82d_wm.jpg",
                    List.of(
                            vnd(46615004, 23_000_000, 2, 2, 66),
                            vnd(46359491, 20_000_000, 2, 2, 65),
                            vnd(40519412, 21_000_000, 2, 2, 71),
                            vnd(46607906, 22_000_000, 2, 2, 65),
                            vnd(45848932, 28_000_000, 2, 2, 70)
                    )),

            new House("Azura", "339 Trần Hưng Đạo", "Đà Nẵng", AN_HAI, 16.0717006, 108.2293831,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-can-ho-cao-cap-azura",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/02/18/20260218135320-c355_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2026/02/18/20260218135320-b7e6_wm.jpg",
                    List.of(
                            vnd(45163934, 40_000_000, 2, 2, 120),
                            vnd(46485493, 33_000_000, 2, 2, 100),
                            vnd(46471948, 33_000_000, 2, 1, 103),
                            vnd(46369539, 20_000_000, 2, 2, 103),
                            vnd(46053655, 20_000_000, 1, 1, 65)
                    )),

            new House("F.Home", "16 Lý Thường Kiệt", "Đà Nẵng", HAI_CHAU, 16.0805112, 108.2206207,
                    "https://batdongsan.com.vn/cho-thue-can-ho-chung-cu-khu-can-ho-f-home",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2023/04/22/20230422112801-bac5_wm.jpg",
                    "https://file4.batdongsan.com.vn/resize/1275x717/2023/04/22/20230422112801-a4b4_wm.jpg",
                    List.of(
                            vnd(37070378, 20_000_000, 3, 3, 130),
                            vnd(43020106, 12_000_000, 2, 2, 64),
                            vnd(40818590, 16_000_000, 2, 2, 78),
                            vnd(40178019, 15_000_000, 1, 2, 70),
                            vnd(37986994, 18_000_000, 2, 2, 104)
                    ))
    );

    private static Listing usd(int id, int price, int bedrooms, int bathrooms, double area) {
        return new Listing(id, price * SEED_VND_PER_USD, price, bedrooms, bathrooms, area, null, null, null);
    }

    private static Listing vnd(int id, long price, int bedrooms, int bathrooms, double area) {
        return vnd(id, price, bedrooms, bathrooms, area, null);
    }

    private static Listing vnd(int id, long price, int bedrooms, int bathrooms, double area, String sourceUrl) {
        return new Listing(id, price, null, bedrooms, bathrooms, area, sourceUrl, null, null);
    }

    private static Listing joo(int id, long price, int bedrooms, double area, String photoUrl,
                               String additionalPhotoUrl) {
        return new Listing(id, price, null, bedrooms, 0, area, "https://www.joohouse.vn/phong/" + id,
                photoUrl, additionalPhotoUrl);
    }

    private VietnamRentalSeedData() {}
}
