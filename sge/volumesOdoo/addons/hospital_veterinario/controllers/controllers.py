# -*- coding: utf-8 -*-
# from odoo import http


# class HospitalVeterinario(http.Controller):
#     @http.route('/hospital_veterinario/hospital_veterinario', auth='public')
#     def index(self, **kw):
#         return "Hello, world"

#     @http.route('/hospital_veterinario/hospital_veterinario/objects', auth='public')
#     def list(self, **kw):
#         return http.request.render('hospital_veterinario.listing', {
#             'root': '/hospital_veterinario/hospital_veterinario',
#             'objects': http.request.env['hospital_veterinario.hospital_veterinario'].search([]),
#         })

#     @http.route('/hospital_veterinario/hospital_veterinario/objects/<model("hospital_veterinario.hospital_veterinario"):obj>', auth='public')
#     def object(self, obj, **kw):
#         return http.request.render('hospital_veterinario.object', {
#             'object': obj
#         })
