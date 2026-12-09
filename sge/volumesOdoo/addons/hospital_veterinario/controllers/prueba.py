# -*- coding: utf-8 -*-
from odoo import http
from odoo.http import request


class HospitalVeterinario(http.Controller):
    @http.route('/hospital_veterinario',type='http', auth='public', website=True)
    def index(self, **kw):
        return "Hello, world"