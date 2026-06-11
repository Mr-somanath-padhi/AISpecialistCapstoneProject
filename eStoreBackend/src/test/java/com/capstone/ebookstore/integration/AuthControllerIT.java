// @SpringBootTest
// @AutoConfigureMockMvc
// class AuthControllerIT {

//     @Autowired
//     private MockMvc mockMvc;

//     @Test
//     void shouldRegisterUser()
//             throws Exception {

//         String body = """
//         {
//           "username":"john",
//           "email":"john@test.com",
//           "password":"password"
//         }
//         """;

//         mockMvc.perform(

//                 post("/api/auth/register")

//                         .contentType(
//                                 MediaType.APPLICATION_JSON
//                         )

//                         .content(body)

//         )
//                 .andExpect(
//                         status().isOk()
//                 );
//     }
// }